import { Dispatch } from '@reduxjs/toolkit';
import API from '../../../utils/apiHelper';
import { hideLoader, showLoader } from '../app/appSlice';

export const createTicketAssistenza = async (dispatch: Dispatch, payload?: any): Promise<boolean> => {
  try {
    dispatch(showLoader());
    const endpoint = `/assistenza/apriTicket`;
    const res = await API.post(endpoint, payload, {
      headers: {
        'Content-Type': 'application/json',
      },
    });

    return res?.data != null ? true : false;
  } catch (error) {
    console.log('createTicketAssistenza error', error);
    return false;
  } finally { 
    dispatch(hideLoader()); 
  }
};

export const getTematicheAssistenza = async (dispatch: Dispatch) => {
  try {
    dispatch(showLoader());
    const endpoint = `/assistenza/tematiche`;
    const res = await API.post(endpoint);

    return res?.data;
  } catch (error) {
    console.log('createTicketAssistenza error', error);
    return false;
  }finally { 
    dispatch(hideLoader()); 
  }
};
