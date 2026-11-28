import { Component, OnInit, inject, signal } from '@angular/core';
import { SagaService } from './services/saga.service';
import { DetalheSaga, Saga } from './models/saga.model';

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App implements OnInit {
  private readonly sagaService = inject(SagaService);

  sagas = signal<Saga[]>([]);
  sagaSelecionada = signal<Saga | null>(null);
  detalheSelecionado = signal<DetalheSaga | null>(null);
  carregando = signal<boolean>(true);
  erro = signal<string | null>(null);

  ngOnInit(): void {
    this.carregarSagas();
  }

  carregarSagas(): void {
    this.sagaService.listarTodas().subscribe({
      next: (dados) => {
        this.sagas.set(dados);
        this.carregando.set(false);
        if (dados.length > 0) {
          this.selecionarSaga(dados[0]);
        }
      },
      error: () => {
        this.erro.set('Não foi possível conectar ao Santuário (verifique se o backend está rodando na porta 8080).');
        this.carregando.set(false);
      }
    });
  }

  selecionarSaga(saga: Saga): void {
    this.sagaSelecionada.set(saga);
    this.detalheSelecionado.set(null);

    this.sagaService.buscarDetalhes(saga.idSaga).subscribe({
      next: (detalhe) => this.detalheSelecionado.set(detalhe)
    });
  }
}
