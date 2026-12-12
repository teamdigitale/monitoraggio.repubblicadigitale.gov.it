import React, { useCallback, useRef, useState } from 'react';
import CsvInstructions from './CsvInstructions';
import ActivityReportTable from '../ActivityReportTable/ActivityReportTable';
import { DataUploadContext } from '../../contexts/DataUploadContext';
import CSVFileHandler from './CSVFileHandler/CSVFileHandler';
import { ElaboratoCsvRequest } from '../../models/ElaboratoCsvRequest.model';
import { useAppSelector } from '../../redux/hooks';
import { selectProfile } from '../../redux/features/user/userSlice';
import { useLocation, useNavigate } from 'react-router-dom';
import { Button, Icon } from 'design-react-kit';


export default function DataUploadPage() {
  const searchRef = useRef<{ search: () => void }>(null);
  const { codiceRuolo: userRole } = useAppSelector(selectProfile) || {};
  const [elaboratedCSV, setElaboratedCSV] = useState<ElaboratoCsvRequest | undefined>(undefined);
  const triggerSearch = useCallback(() => {
    if (searchRef && searchRef.current) {
      searchRef.current.search();
    }
  }, [searchRef]);

  const setParsedData = useCallback(
    (elaborato: ElaboratoCsvRequest | undefined) => {
      setElaboratedCSV(elaborato);

    },
    []
  );

  const contextValue = {
    search: triggerSearch,
    parsedData: elaboratedCSV,
    setParsedData: setParsedData,
  };

  const location = useLocation();
  const navigate = useNavigate();

  const isMonitoringPage = location.search.includes('monitoring');

  const handleButtonClick = () => {
    navigate('/area-dati/monitoraggio-caricamenti-massivi');
  };

  return (
    <DataUploadContext.Provider value={contextValue}>
      {isMonitoringPage && (
        <Button
        onClick={handleButtonClick}
        aria-label='torna indietro'
      >
        <Icon
          icon='it-chevron-left'
          color='primary'
          aria-label='torna indietro'
          aria-hidden
        />
        <span className='primary-color'>Torna a Monitoraggio</span>
      </Button>
      )}
      <div className='row my-4'>
        <div className='col'>
          <h1 className='text-primary csv-title-page-size '>
            Caricamento massivo dei dati sui servizi
          </h1>
        </div>
      </div>
      <div className='row'>
        <div className='col-12'>
          {userRole === 'DTD' ? (
            <ActivityReportTable ref={searchRef} />
          ) : (
            <>
              <div className='row justify-content-between align-items-center mb-5'>
                <div className='col-12 col-md-6'>
                  <CsvInstructions />
                </div>
                <div className='col-12 col-md-6 align-self-stretch'>
                  <CSVFileHandler />
                </div>
              </div>
              <div className='row'>
                <div className='col-12'>
                  <ActivityReportTable ref={searchRef} />
                </div>
              </div>
            </>
          )}
        </div>
      </div>
    </DataUploadContext.Provider>
  );
}
