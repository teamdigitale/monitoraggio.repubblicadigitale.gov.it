import { useEffect } from 'react';
import { useLocation } from 'react-router-dom';
import {
  resetAppState,
  resetCustomBreadcrumb,
  resetInfoIdsBreadcrumb,
  showBreadCrumb,
} from '../redux/features/app/appSlice';
import { resetUserDetails } from '../redux/features/administrativeArea/administrativeAreaSlice';
import { resetAreaCittadiniState } from '../redux/features/citizensArea/citizensAreaSlice';
import { resetModalState } from '../redux/features/modal/modalSlice';
import { useAppDispatch } from '../redux/hooks';
import { scrollTo } from '../utils/common';
import { validateSession } from '../utils/sessionHelper';

const LocationInterceptor = () => {
  const dispatch = useAppDispatch();
  const location = useLocation();

  useEffect(() => {
    // TODO subscribe here all reset actions
    //dispatch(resetEntityState());
    dispatch(resetAreaCittadiniState());
    dispatch(resetModalState());
    dispatch(resetAppState());
    dispatch(showBreadCrumb());
    dispatch(resetCustomBreadcrumb());
    dispatch(resetInfoIdsBreadcrumb());
    dispatch(resetUserDetails());
    scrollTo(0);
    validateSession();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [location.pathname]);

  return null;
};

export default LocationInterceptor;
