import React, { useEffect, useState } from 'react';
import clsx from 'clsx';
import './bachecaDigitaleWidget.scss';
import CardShowcase, {
  BachecaCardI,
} from '../../../../../components/CardShowcase/cardShowcase';
import { useAppSelector } from '../../../../../redux/hooks';
import { selectDevice } from '../../../../../redux/features/app/appSlice';
import { getBachecaItems } from '../../../../../services/bachecaService';
import Slider, {
  formatSlides,
} from '../../../../../components/General/Slider/Slider';
import { getMediaQueryDevice } from '../../../../../utils/common';
import { EmptySection, LoadingSpinner } from '../../../../../components';

const newsPagination = {
  desktop: 24,
  mobile: 8,
  tablet: 12,
};

const carouselPagination = {
  desktop: 6,
  mobile: 1,
  tablet: 3,
};

const BachecaDigitaleWidget: React.FC = () => {
  const device = useAppSelector(selectDevice);
  const [newsList, setNewsList] = useState<BachecaCardI[]>([]);
  const [isLoading, setIsLoading] = useState<boolean>(true);

  const newsWidgetSet = async () => {
    setIsLoading(true);
    try {
      const itemPerPage = newsPagination[getMediaQueryDevice(device)];
      setNewsList(await getBachecaItems(itemPerPage));
    } catch (e) {
      setNewsList([]);
    }
    setIsLoading(false);
  };

  useEffect(() => {
    newsWidgetSet();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  return (
    <div className='py-5'>
      <div className='container'>
        <h2 className='h3 text-primary mb-3'>Bacheca</h2>
        {device.mediaIsPhone && <div className='title-border-box my-3' />}
        <div
          className={clsx(
            !device.mediaIsPhone
              ? 'mb-5 d-flex justify-content-between align-items-center'
              : 'mb-4'
          )}
        >
          <p
            className={clsx(
              'text-primary',
              !device.mediaIsPhone && 'responsive-width'
            )}
          >
            Scopri gli annunci da non perdere rivolti alla community dei
            facilitatori.
          </p>
        </div>
      </div>
      <div className='container'>
        <span className='sr-only'>
          {'La bacheca presenta ' + (newsList?.length || 0) + ' annunci'}
        </span>
        {isLoading ? (
          <LoadingSpinner />
        ) : newsList?.length ? (
          <Slider isItemsHome={!device.mediaIsPhone} widgetType='news'>
            {formatSlides(
              newsList.slice(0, newsPagination[getMediaQueryDevice(device)]),
              carouselPagination[getMediaQueryDevice(device)]
            ).map((el, i) => (
              <div key={`slide-${i}`} className='d-flex flex-wrap align-cards w-100'>
                {el.map((e: BachecaCardI, index: number) => (
                  <div key={`card-${i}-${index}`} className='flex-grow-0 mt-2 mb-3 mr-2'>
                    <CardShowcase {...e} isHome={true} />
                  </div>
                ))}
              </div>
            ))}
          </Slider>
        ) : (
          <EmptySection title='Non ci sono annunci' />
        )}
      </div>
    </div>
  );
};

export default BachecaDigitaleWidget;
