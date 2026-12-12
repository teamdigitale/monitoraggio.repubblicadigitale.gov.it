import { Dispatch, Selector } from '@reduxjs/toolkit';
import API from '../../../utils/apiHelper';
import { hideLoader, showLoader } from '../app/appSlice';
import {
  login,
  logout,
  setUserContext,
  setUserProfile,
  UserProfileI,
} from './userSlice';
import {
  clearSessionValues,
  getSessionValues,
  setSessionValues,
} from '../../../utils/sessionHelper';
import { RootState } from '../../store';
import { isActiveProvisionalLogin } from '../../../pages/common/Auth/auth';


const COGNITO_HREF = `${process?.env?.REACT_APP_COGNITO_FE_REDIRECT_URL}`

const COGNITO_HREF_NO_SPID =`${process?.env?.REACT_APP_COGNITO_FE_REDIRECT_URL}/accesso_alternativo`

export const getUserHeaders = () => {
  const { codiceFiscale, id: idUtente, cfUtenteLoggato } = JSON.parse(getSessionValues('user'));
  const { codiceRuolo, idProgramma, idProgetto, idEnte, codiceRuoloUtenteLoggato } = JSON.parse(
    getSessionValues('profile')
  );

  return {
    codiceFiscale: isActiveProvisionalLogin
      ? codiceFiscale?.toUpperCase()
      : undefined,
    codiceRuolo: isActiveProvisionalLogin ? codiceRuolo : undefined,
    cfUtenteLoggato,
    codiceRuoloUtenteLoggato,
    idProgramma,
    idProgetto,
    idUtente,
    idEnte,
  };
};

export const SessionCheck = async (dispatch: any) => {
  try {
    dispatch(showLoader());
    const user = JSON.parse(getSessionValues('user'));
    if (user?.codiceFiscale) {
      const validContext = await dispatch(
        CreateUserContext(user.codiceFiscale)
      );
      if (validContext) {
        const profile = JSON.parse(getSessionValues('profile'));
        if (profile?.codiceRuolo) {
          const validProfile = await dispatch(SelectUserRole(profile));
          if (validProfile) {
            dispatch(login());
          } else {
            dispatch(logout());
          }
        } else {
          dispatch(logout());
        }
      } else {
        dispatch(logout());
      }
    } else {
      dispatch(logout());
    }
  } catch (error) {
    console.log('SessionCheckAction error', error);
  } finally {
    dispatch(hideLoader());
    // eslint-disable-next-line no-unsafe-finally
    return true;
  }
};

const CreateUserContextAction = { type: 'user/CreateUserContext' };
export const CreateUserContext =
  (cfUtenteLoggato ?: string) => async (dispatch: Dispatch) => {
    try {
      dispatch({ ...CreateUserContextAction, cfUtenteLoggato  }); // TODO manage dispatch for dev env only
      dispatch(showLoader());

      const res = await API.post(`${process?.env?.GESTIONE_UTENTE}contesto`, {cfUtenteLoggato});

      if (res?.data) {
        dispatch(setUserContext(res.data));
        return res.data;
      }
      return false;
    } catch (error) {
      console.log('CreateUserContext error', error);
      return false;
    } finally {
      dispatch(hideLoader());
    }
  };

const SelectUserRoleAction = { type: 'user/SelectUserRole' };
export const SelectUserRole =
  (profile: UserProfileI, saveSession = false) =>
  async (dispatch: Dispatch, select: Selector) => {
    try {
      dispatch({ ...SelectUserRoleAction }); // TODO manage dispatch for dev env only
      dispatch(showLoader());
      const {
        // eslint-disable-next-line @typescript-eslint/ban-ts-comment
        // @ts-ignore
        user: {
          user: { codiceFiscale },
        },
      } = select((state: RootState) => state);
      let request;
      if (codiceFiscale && profile?.codiceRuolo) {
        const { codiceRuolo, idProgramma, idProgetto, idEnte } = profile;
        setSessionValues('profile', profile);
            request = {
              cfUtente: codiceFiscale,
              cfUtenteLoggato: codiceFiscale,
              codiceRuolo: codiceRuolo,
              codiceRuoloUtenteLoggato: codiceRuolo,
              idProgramma,
              idProgetto,
              idEnte,
            }
  
        }
        const res = await API.post(`${process?.env?.GESTIONE_UTENTE}contesto/sceltaProfilo`, request);
        if (res) {
          dispatch(setUserProfile({ ...profile, saveSession }));
          return true;
        }
    } catch (error) {
      console.log('SelectUserRole error', error);
      clearSessionValues('profile');
    } finally {
      dispatch(hideLoader());
    }
  };

const EditUserAction = { type: 'user/EditUser' };
export const EditUser =
  (newUser: any) => async (dispatch: Dispatch, select: Selector) => {
    try {
      dispatch({ ...EditUserAction });
      dispatch(showLoader());
      const {
        // eslint-disable-next-line @typescript-eslint/ban-ts-comment
        // @ts-ignore
        user: {
          user: { codiceFiscale },
        },
      } = select((state: RootState) => state);
      if (newUser?.codiceFiscale === codiceFiscale) {
        const res = await API.post(`${process?.env?.GESTIONE_UTENTE}contesto/confermaIntegrazione`, {
          ...newUser,
          abilitazioneConsensoTrattamentoDatiPersonali: true,
        });

        if (res) {
          await new Promise((resolve) => setTimeout(resolve, 2000));
          return true;
        }
      }
    } catch (error) {
      console.log('EditUser error', error);
    } finally {
      dispatch(hideLoader());
    }
  };

const UploadUserPicAction = { type: 'user/UploadUserPic' };
export const UploadUserPic =
  (multipartifile: any, userId?: string) => async (dispatch: Dispatch) => {
    try {
      dispatch({ ...UploadUserPicAction }); // TODO manage dispatch for dev env only
      dispatch(showLoader());
      const { idUtente } = getUserHeaders();
      const formData = new FormData();
      formData.append('multipartifile', multipartifile, multipartifile.name);
      const res = await API.post(
        `/utente/upload/immagineProfilo/${userId || idUtente}`,
        formData,
        {
          headers: {
            'Content-Type': 'multipart/form-data',
          },
          timeout: 60000,
        }
      );

      return !!res?.data;
    } catch (error) {
      console.log('UploadUserPic error', error);
      return false;
    } finally {
      dispatch(hideLoader());
    }
  };

/* TO IMPLEMENT WHEN THE API WILL BE AVAILABLE */
const RemoveUserPicAction = { type: 'user/RemoveUserPic' };
export const RemoveUserPic =
  (userId?: string) => async (dispatch: Dispatch) => {
    try {
      dispatch({ ...RemoveUserPicAction }); // TODO manage dispatch for dev env only
      dispatch(showLoader());
      const { idUtente } = getUserHeaders();
      const formData = new FormData();
      formData.append('noImage', '');
      const res = await API.post(
        `/utente/upload/immagineProfilo/${userId || idUtente}`,
        formData,
        {
          headers: {
            'Content-Type': 'noImage/formData',
          },
        }
      );
      return res;
    } catch (error) {
      console.log('RemoveUserPic error', error);
      return false;
    } finally {
      dispatch(hideLoader());
    }
  };

const LogoutRedirectAction = { type: 'user/LogoutRedirect' };
export const LogoutRedirect = () => async (dispatch: Dispatch, select: Selector) => {
  try {
    dispatch({ ...LogoutRedirectAction }); // TODO manage dispatch for dev env only
    dispatch(showLoader());
     const state = select((state: RootState) => state);
    // eslint-disable-next-line @typescript-eslint/ban-ts-comment
    // @ts-ignore
    const loginType = state.user.loginType;
    const currentCognitoHref = loginType=="nospid" ? COGNITO_HREF_NO_SPID : COGNITO_HREF;
    const logoutRedirectUrl = currentCognitoHref.replace('/auth', '');
    clearSessionValues();
    console.log('Logout Redirect to', logoutRedirectUrl);
    window.location.replace(logoutRedirectUrl);
  } catch (error) {
    console.log('LogoutRedirect error', error);
  }
};
