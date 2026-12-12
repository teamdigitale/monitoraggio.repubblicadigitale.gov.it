import React from 'react';
import HeroHome from './components/HeroHome/HeroHome';
import BachecaDigitaleWidget from './components/BachecaDigitaleWidget/bachecaDigitaleWidget';
import { Container } from 'design-react-kit';
import useGuard from '../../../hooks/guard';

const Home: React.FC = () => {
  const { hasUserPermission } = useGuard();
  return (
    <>
      <section aria-label='Home'>
        <HeroHome />
      </section>
      {hasUserPermission(['list.news']) ? (
        <section aria-label='Bacheca digitale'>
          <Container>
            <BachecaDigitaleWidget />
          </Container>
        </section>
      ) : null}
    </>
  );
};

export default Home;
