import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DetalheSaga, Saga } from '../models/saga.model';

@Injectable({
  providedIn: 'root'
})
export class SagaService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = 'http://localhost:8080/api/v1/sagas';

  listarTodas(): Observable<Saga[]> {
    return this.http.get<Saga[]>(this.apiUrl);
  }

  buscarDetalhes(idSaga: string): Observable<DetalheSaga> {
    return this.http.get<DetalheSaga>(`${this.apiUrl}/${idSaga}/detalhes`);
  }
}
