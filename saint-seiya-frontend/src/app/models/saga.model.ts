export interface Saga {
  idSaga: string;
  nomeSaga: string;
  ordemCronologica: number;
  descricaoSaga: string;
}

export interface DetalheSaga {
  id: string;
  idSaga: string;
  curiosidades: string[];
  eventosMarcantes: string[];
  linksMidia: string[];
}
