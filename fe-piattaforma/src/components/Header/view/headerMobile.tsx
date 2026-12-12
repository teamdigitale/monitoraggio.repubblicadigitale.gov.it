import React, { memo, useState } from 'react';
import clsx from 'clsx';
import { NavLink, useNavigate } from 'react-router-dom';
import {
  Button,
  Dropdown,
  DropdownMenu,
  DropdownToggle,
  Icon,
} from 'design-react-kit';
//import LogoMobile from '/public/assets/img/logo-mobile.png';
//import LogoMobile from '/public/assets/img/logo_tmp3.png';
import { HeaderI } from '../header';
import HamburgerMenu from '../../HamburgerMenu/hamburgerMenu';
import { openModal } from '../../../redux/features/modal/modalSlice';
import {
  AvatarSizes,
  AvatarTextSizes,
} from '../../Avatar/AvatarInitials/avatarInitials';
import { defaultRedirectUrl } from '../../../routes';

import UserAvatar from '../../Avatar/UserAvatar/UserAvatar';
import { LogoutRedirect } from '../../../redux/features/user/userThunk';

const HeaderMobile: React.FC<HeaderI> = ({
  dispatch,
  user,
  userProfile,
  isLogged,
  menuRoutes,
  profilePicture,
}) => {
  const [openUser, setOpenUser] = useState<boolean>(false);
  const navigate = useNavigate();
  const userDropdownOptions = [
    { optionName: 'Il mio profilo', action: () => navigate('/area-personale') },
  ];
  const isAssistenzaPage = location.pathname === '/richiesta-assistenza';

  const userDropDown = () => (
    <Dropdown
      className='p-0 header-container__top__user-dropdown mr-4 position-relativ'
      isOpen={openUser}
      toggle={() => setOpenUser(!openUser)}
      direction='down'
    >
      <div
        className={clsx(
          'header-container__top__user',
          'd-inline-flex',
          'align-items-center',
          'text.white',
          'primary-bg-b2',
          'header-panel-btn',
          'border-right',
          'complementary-1-color-a1',
          'shadow-none'
        )}
        id='dropdownMenuButtonMobile'
        role='button'
        aria-haspopup='true'
        data-toggle='dropdown'
        aria-expanded={openUser}
        onClick={() => setOpenUser(!openUser)}
        onKeyDown={(e) => {
          if (e.key === ' ') {
            setOpenUser(!openUser);
          }
        }}
        tabIndex={0}
      >
        <UserAvatar
          avatarImage={profilePicture}
          user={{ uSurname: user?.cognome, uName: user?.nome }}
          size={AvatarSizes.Small}
          font={AvatarTextSizes.Small}
          lightColor
        />
        <div
          className={clsx(
            'd-flex',
            'flex-row',
            'justify-content-start',
            'user-description'
          )}
        >
          <span className='h6 font-weight-light'>
            {/*<em>{getRoleLabel(userProfile?.codiceRuolo)}</em>*/}
            <em>{`${userProfile?.descrizioneRuolo}${
              userProfile?.nomeEnte ? ` ${userProfile.nomeEnte}` : ''
            }`}</em>
          </span>
        </div>
        <div className='ml-2'>
          <Icon
            size=''
            color='white'
            icon='it-expand'
            role='button'
            aria-label='Espandi menù'
            aria-hidden
          />
        </div>
      </div>
      <DropdownToggle caret className='d-none' aria-hidden={true} />
      <div className='position-relative w-100'>
        <DropdownMenu
          role='menu'
          className='header-container__dropdown'
          tag='ul'
        >
          {userDropdownOptions.map((item, index) => (
            <li
              key={index}
              role='none'
              className='px-4'
              onClick={() => setOpenUser(!openUser)}
            >
              <Button
                className={clsx(
                  'primary-color-b1',
                  'py-2',
                  'w-100',
                  'd-flex',
                  'justify-content-between'
                )}
                role='menuitem'
                onClick={item.action}
              >
                <span>{item.optionName}</span>
                <Icon
                  icon='it-chevron-right'
                  color='primary'
                  size='sm'
                  aria-label='Seleziona'
                  aria-hidden
                />
              </Button>
            </li>
          ))}
          {(user?.profiliUtente?.length || 0) > 1 ? (
            <li role='none' className='px-4'>
              <Button
                className={clsx(
                  'primary-color-b1',
                  'py-2',
                  'w-100',
                  'd-flex',
                  'justify-content-between'
                )}
                role='menuitem'
                onClick={() =>
                  dispatch(openModal({ id: 'switchProfileModal' }))
                }
              >
                <span>Cambia ruolo</span>
                <Icon
                  icon='it-chevron-right'
                  color='primary'
                  size='sm'
                  aria-label='Seleziona'
                  aria-hidden
                />
              </Button>
            </li>
          ) : null}
          {isLogged ? (
            <li role='none' className='px-4 header-container__divider'>
              <Button
                className={clsx(
                  'primary-color-b1',
                  'py-2',
                  'w-100',
                  'd-flex',
                  'justify-content-between'
                )}
                role='menuitem'
                onClick={() => {
                  dispatch(LogoutRedirect());
                }}
              >
                <span>Esci</span>
                <Icon
                  icon='it-external-link'
                  color='primary'
                  size='sm'
                  aria-label='Esci'
                  aria-hidden
                />
              </Button>
            </li>
          ) : null}
        </DropdownMenu>
      </div>
    </Dropdown>
  );
  const [isOpen, setIsOpen] = useState(false);
  return (
    <header
      className={clsx('header-container', isLogged && 'user-logged', 'w-100')}
    >
      {isLogged && !isAssistenzaPage &&(
        <div
          className={clsx(
            'container',
            'header-container__top',
            'd-flex',
            'justify-content-between',
            'align-items-center',
            isLogged ? 'text.white primary-bg-b2' : '',
            'w-100'
          )}
        >
          <HamburgerMenu
            open={isOpen}
            setOpen={setIsOpen}
            menuRoutes={menuRoutes}
          />
          <div
            className={clsx(
              'd-flex',
              'align-items-center',
              'justify-content-between',
              'my-0',
              'mobile-top-container',
              'w-100'
            )}
          >
            {isLogged ? (
              <>
                {userDropDown()}
              </>
            ) : null}
          </div>
        </div>
      )}
      <div
        className={clsx(
          'header-container__main',
          'd-flex',
          'align-items-center',
          'justify-content-between',
          'w-100',
          isLogged && 'primary-bg'
        )}
        style={!isLogged ?{ backgroundColor: '#004D99' }: {}}
      >
        <div className='container d-flex align-items-center'>
          {isLogged && !isAssistenzaPage &&(
            <Button
              onClick={() => setIsOpen(true)}
              className='primary-bg-a6 px-2'
            >
              <Icon
                icon='it-burger'
                size='sm'
                color='white'
                aria-label='hamburger menu'
              />
            </Button>
          )}
          <div
            className={clsx(
              'flex-direction-row',
              'justify-content-between',
              'mr-auto',
              'py-3',
              'ml-2'
            )}
          >
            <NavLink to={defaultRedirectUrl} replace className='anchor-reset'>
              {/*<img
                src={LogoMobile}
                alt='logo'
                style={{width: 'auto', height: '74px'}}
              />*/}
              <div className='h3 text-white m-0'>Facilita</div>
              <div className='text-white m-0'>
                  La piattaforma dei servizi di facilitazione digitale
                </div>
            </NavLink>
          </div>
        </div>
      </div>
    </header>
  );
};
export default memo(HeaderMobile);
