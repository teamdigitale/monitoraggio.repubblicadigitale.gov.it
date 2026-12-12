import React, { useEffect, useState } from 'react';
import clsx from 'clsx';
import { CardProps, CardText, CardTitle, Col, Icon } from 'design-react-kit';
import Heart from '/public/assets/img/hollow-blue-heart.png';
import bookmark from '/public/assets/img/bookmark.png';
import './cardShowcase.scss';
import { useAppSelector } from '../../redux/hooks';
import { selectDevice } from '../../redux/features/app/appSlice';
import HTMLParser from '../General/HTMLParser/HTMLParse';
import coverPlaceholder from '/public/assets/img/placeholder-news.png';
import placeholder_1200x650 from '/public/assets/img/placeholder_1200x650.jpeg'
import { formatDate } from '../../utils/datesHelper';

/**
 * Dati di una singola scheda della Bacheca.
 * Il tipo e' indipendente dalla sorgente dati (la sorgente definitiva
 * sara' realizzata in seguito).
 */
export interface BachecaCardI extends CardProps {
  id?: string | undefined;
  title?: string | undefined;
  description?: string | undefined;
  entity?: string | undefined;
  date?: string | undefined;
  cover?: string | undefined;
  category_label?: string | undefined;
  highlighted?: boolean | undefined;
  isHome?: boolean | undefined;
  likes?: string | undefined;
  comment_count?: number | undefined;
  views?: string | undefined;
  /** Azione al click sulla scheda (es. apertura del dettaglio). */
  onClick?: () => void;
}

const CardShowcase: React.FC<BachecaCardI> = (props) => {
  const {
    title,
    description,
    entity,
    date,
    likes,
    comment_count,
    cover,
    category_label,
    views,
    highlighted,
    isHome,
    onClick,
  } = props;

  const [imageSrc, setImageSrc] = useState<string>(placeholder_1200x650);
  const device = useAppSelector(selectDevice);
  const isMobile = device.mediaIsPhone;

  useEffect(() => {
    const loadImage = async () => {
      if (cover) {
        const img = new Image();
        img.src = cover;
        img.onload = () => setImageSrc(cover);
      } else{
        setImageSrc(coverPlaceholder)
      }
    };
    loadImage();
  }, [cover]);

  const navigateTo = () => {
    if (onClick) onClick();
  };
  
  return (
    <div
      role='button'
      className={clsx(
        'showcase-card bg-white',
        highlighted ? 'showcase-card__marked' : null
      )}
      onKeyDown={(e) => {
        if (e.key === ' ') {
          e.preventDefault();
          navigateTo();
        }
      }}
      onClick={navigateTo}
      tabIndex={0}
      aria-label={`Categoria: ${category_label}. Data: ${
        date && formatDate(date, 'shortDate')
      }. Titolo news: ${title}. Descrizione: ${description?.replace(
        /<[^>]+>/g,
        ''
      )}. Editore: ${entity}. ${likes} like. ${comment_count} ${
        Number(comment_count) === 1 ? 'commento' : 'commenti'
      }. ${views} ${
        Number(views) === 1 ? 'visualizzazione' : 'visualizzazioni'
      }`}
    >
      <div className='position-relative img-height-placeholder'>
        <div className='w-100'>
          <img
            src={imageSrc}
            title='img title'
            alt={`anteprima ${title}`}
            aria-hidden
            className='responsive'
          />
        </div>
        {highlighted ? (
          <div className='showcase-card__bookmark'>
            <Icon
              color='primary'
              icon={bookmark}
              size='lg'
              aria-label='bookmark'
              aria-hidden
              className='showcase-card__icon-bookmark'
            />
          </div>
        ) : null}
      </div>
      <div
        className={clsx(
          'bg-white',
          isMobile ? 'mx-4' : 'px-4',
          'd-flex',
          'flex-column',
          highlighted ? 'showcase-card__body' : null
        )}
      >
        <Col className='text-left'>
          {category_label ? (
            <div
              className={clsx(
                'showcase-card__pre-title',
                highlighted
                  ? 'my-4 pt-3 showcase-card__highlighted-pre-title'
                  : 'mb-4 mt-2 pt-1'
              )}
            >
              <span className='font-weight-bold'>
                {category_label}
              </span>
            </div>
          ) : null}
          {title ? (
            <CardTitle
              tag='p'
              className='showcase-card__title font-weight-bold'
            >
              {title}
            </CardTitle>
          ) : null}
          {description ? (
            <CardText className='showcase-card__text mb-3 text-serif'>
              <HTMLParser html={description} />
            </CardText>
          ) : null}
          {entity ? (
              <div className='d-flex align-items-center'>
                <Icon
                  icon='it-pa'
                  fill='#2578CB'
                  aria-label='Editore'
                  aria-hidden
                />
                <p className='showcase-card__authority ml-2 text-serif font-weight-bold'>
                  {entity}
                </p>
              </div>
            ) : (
            <div className='pt-4 pb-3'></div>
          )}
          
        </Col>
        <div
          className={clsx(
            'd-flex',
            'flex-row',
            'justify-content-between',
            'showcase-card__icon-container-alignment'
          )}
        >
          <span className='showcase-card__pre-title mt-1'>
            {date ? `${formatDate(date, 'shortDate')}` : ''}
          </span>
          {!isHome && ( // Condiziona la visualizzazione delle icone
            <div className='d-flex'>
              <div
                className={clsx(
                  'd-flex',
                  'align-items-center',
                  'category-top',
                  'mr-2'
                )}
              >
                <Icon
                  color='note'
                  icon={Heart}
                  size='xs'
                  aria-label='Like'
                  aria-hidden
                />
                <span className='showcase-card__span-icons pl-1'>{likes}</span>
              </div>
              <div
                className={clsx(
                  'category-top',
                  'mr-2',
                  'd-flex',
                  'align-items-center'
                )}
              >
                <Icon
                  color='note'
                  icon='it-comment'
                  size='sm'
                  aria-label='Commento'
                  aria-hidden
                  style={{ fill: '#0073E5' }}
                />
                <span className='showcase-card__span-icons pl-1'>
                  {comment_count}
                </span>
              </div>
              <div
                className={clsx('category-top', 'd-flex', 'align-items-center')}
              >
                <Icon
                  color='note'
                  icon='it-password-visible'
                  size='sm'
                  aria-label='Views'
                  aria-hidden
                  style={{ fill: '#0073E5' }}
                />
                <span className='showcase-card__span-icons pl-1'>{views}</span>
              </div>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default CardShowcase;