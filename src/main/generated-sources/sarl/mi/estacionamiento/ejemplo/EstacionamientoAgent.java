package mi.estacionamiento.ejemplo;

import io.sarl.api.core.DefaultContextInteractions;
import io.sarl.api.core.Destroy;
import io.sarl.api.core.Initialize;
import io.sarl.api.core.Lifecycle;
import io.sarl.api.core.Logging;
import io.sarl.lang.core.Agent;
import io.sarl.lang.core.AtomicSkillReference;
import io.sarl.lang.core.DynamicSkillProvider;
import io.sarl.lang.core.Event;
import io.sarl.lang.core.annotation.ImportedCapacityFeature;
import io.sarl.lang.core.annotation.PerceptGuardEvaluator;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticMember;
import io.sarl.lang.core.scoping.extensions.cast.PrimitiveCastExtensions;
import jakarta.inject.Inject;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;

@SarlSpecification("0.15")
@SarlElementType(19)
@XbaseGenerated
@SuppressWarnings("all")
public class EstacionamientoAgent extends Agent {
  private int capacidadMaxima = 20;

  private int autosEstacionados = 0;

  private boolean estacionamientoLlenoNotificado = false;

  private int autosRechazados = 0;

  private long tiempoInicio = 0L;

  private long tiempoLlenado = 0L;

  private boolean primerAutoRegistrado = false;

  private void $behaviorUnit$Initialize$0(final Initialize occurrence) {
    if (((occurrence.parameters != null) && (occurrence.parameters.length > 0))) {
      final Object p = occurrence.parameters[0];
      if ((p instanceof Map<?, ?>)) {
        final Map<String, Object> params = ((Map<String, Object>) p);
        boolean _containsKey = params.containsKey("capacidad");
        if (_containsKey) {
          Object _get = params.get("capacidad");
          this.capacidadMaxima = (_get == null ? 0 : PrimitiveCastExtensions.intValue(_get));
        }
      }
    }
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(("[EstacionamientoAgent] Listo para contar autos. Capacidad máxima: " + Integer.valueOf(this.capacidadMaxima)));
  }

  private void $behaviorUnit$AutoLlegaEvent$1(final AutoLlegaEvent occurrence) {
    if ((!this.primerAutoRegistrado)) {
      this.tiempoInicio = System.currentTimeMillis();
      this.primerAutoRegistrado = true;
      Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
      _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(("[EstacionamientoAgent] Primer auto ingresó en: " + Long.valueOf(this.tiempoInicio)));
    }
    if ((this.autosEstacionados < this.capacidadMaxima)) {
      this.autosEstacionados++;
      Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
      _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.info(((("[EstacionamientoAgent] Ingresó un auto de la puerta " + Integer.valueOf(occurrence.puertaId)) + ". Total: ") + 
        Integer.valueOf(this.autosEstacionados)));
      if (((this.autosEstacionados == this.capacidadMaxima) && (!this.estacionamientoLlenoNotificado))) {
        long _currentTimeMillis = System.currentTimeMillis();
        this.tiempoLlenado = (_currentTimeMillis - this.tiempoInicio);
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2.info((("[EstacionamientoAgent] ¡Capacidad máxima alcanzada! Tiempo de llenado: " + Long.valueOf(this.tiempoLlenado)) + " ms"));
        DefaultContextInteractions _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER();
        EstacionamientoLlenoEvent _estacionamientoLlenoEvent = new EstacionamientoLlenoEvent();
        _$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER.emit(_estacionamientoLlenoEvent);
        this.estacionamientoLlenoNotificado = true;
      }
    } else {
      this.autosRechazados++;
      this.warn(
        ((("[EstacionamientoAgent] Auto rechazado (puerta " + Integer.valueOf(occurrence.puertaId)) + 
          "). Estacionamiento lleno. Total rechazados: ") + Integer.valueOf(this.autosRechazados)));
    }
  }

  private void warn(final String string) {
    throw new UnsupportedOperationException("TODO: auto-generated method stub");
  }

  private void $behaviorUnit$Destroy$2(final Destroy occurrence) {
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(("[EstacionamientoAgent] Finalizando agente de conteo. Total final de autos: " + Integer.valueOf(this.autosEstacionados)));
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.info("=== ESTADÍSTICAS ===");
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2.info(("Total de autos ingresados: " + Integer.valueOf(this.autosEstacionados)));
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3.info(("Total de autos rechazados: " + Integer.valueOf(this.autosRechazados)));
    if (this.primerAutoRegistrado) {
      Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_4 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
      _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_4.info((((("Tiempo total de llenado: " + Long.valueOf(this.tiempoLlenado)) + " ms (") + Double.valueOf((this.tiempoLlenado / 1000.0))) + " segundos)"));
    } else {
      Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_5 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
      _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_5.info("No se registraron autos durante la simulación.");
    }
  }

  @Extension
  @ImportedCapacityFeature(Logging.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_LOGGING;

  @SyntheticMember
  @Pure
  private Logging $CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING == null || this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING = $getSkill(Logging.class);
    }
    return $castSkill(Logging.class, this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING);
  }

  @Extension
  @ImportedCapacityFeature(Lifecycle.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE;

  @SyntheticMember
  @Pure
  private Lifecycle $CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE == null || this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE = $getSkill(Lifecycle.class);
    }
    return $castSkill(Lifecycle.class, this.$CAPACITY_USE$IO_SARL_API_CORE_LIFECYCLE);
  }

  @Extension
  @ImportedCapacityFeature(DefaultContextInteractions.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS;

  @SyntheticMember
  @Pure
  private DefaultContextInteractions $CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS == null || this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS = $getSkill(DefaultContextInteractions.class);
    }
    return $castSkill(DefaultContextInteractions.class, this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS);
  }

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$Destroy(final Destroy occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$Destroy$2(occurrence));
  }

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$Initialize(final Initialize occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$Initialize$0(occurrence));
  }

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$AutoLlegaEvent(final AutoLlegaEvent occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$AutoLlegaEvent$1(occurrence));
  }

  @SyntheticMember
  @Override
  public void $getSupportedEvents(final Set<Class<? extends Event>> toBeFilled) {
    super.$getSupportedEvents(toBeFilled);
    toBeFilled.add(Destroy.class);
    toBeFilled.add(Initialize.class);
    toBeFilled.add(AutoLlegaEvent.class);
  }

  @SyntheticMember
  @Override
  public boolean $isSupportedEvent(final Class<? extends Event> event) {
    if (Destroy.class.isAssignableFrom(event)) {
      return true;
    }
    if (Initialize.class.isAssignableFrom(event)) {
      return true;
    }
    if (AutoLlegaEvent.class.isAssignableFrom(event)) {
      return true;
    }
    return false;
  }

  @SyntheticMember
  @Override
  public void $evaluateBehaviorGuards(final Class<?> eventType, final Object event, final Collection<Runnable> callbacks) {
    assert eventType != null;
    assert event != null;
    super.$evaluateBehaviorGuards(eventType, event, callbacks);
    if (Destroy.class.equals(eventType)) {
      final var occurrence = (Destroy) event;
      $guardEvaluator$Destroy(occurrence, callbacks);
    }
    if (Initialize.class.equals(eventType)) {
      final var occurrence = (Initialize) event;
      $guardEvaluator$Initialize(occurrence, callbacks);
    }
    if (AutoLlegaEvent.class.equals(eventType)) {
      final var occurrence = (AutoLlegaEvent) event;
      $guardEvaluator$AutoLlegaEvent(occurrence, callbacks);
    }
  }

  @Override
  @Pure
  @SyntheticMember
  public boolean equals(final Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    EstacionamientoAgent other = (EstacionamientoAgent) obj;
    if (other.capacidadMaxima != this.capacidadMaxima)
      return false;
    if (other.autosEstacionados != this.autosEstacionados)
      return false;
    if (other.estacionamientoLlenoNotificado != this.estacionamientoLlenoNotificado)
      return false;
    if (other.autosRechazados != this.autosRechazados)
      return false;
    if (other.tiempoInicio != this.tiempoInicio)
      return false;
    if (other.tiempoLlenado != this.tiempoLlenado)
      return false;
    if (other.primerAutoRegistrado != this.primerAutoRegistrado)
      return false;
    return super.equals(obj);
  }

  @Override
  @Pure
  @SyntheticMember
  public int hashCode() {
    int result = super.hashCode();
    final int prime = 31;
    result = prime * result + Integer.hashCode(this.capacidadMaxima);
    result = prime * result + Integer.hashCode(this.autosEstacionados);
    result = prime * result + Boolean.hashCode(this.estacionamientoLlenoNotificado);
    result = prime * result + Integer.hashCode(this.autosRechazados);
    result = prime * result + Long.hashCode(this.tiempoInicio);
    result = prime * result + Long.hashCode(this.tiempoLlenado);
    result = prime * result + Boolean.hashCode(this.primerAutoRegistrado);
    return result;
  }

  @SyntheticMember
  public EstacionamientoAgent(final UUID parentID, final UUID agentID) {
    super(parentID, agentID);
  }

  @SyntheticMember
  @Inject
  public EstacionamientoAgent(final UUID parentID, final UUID agentID, final DynamicSkillProvider skillProvider) {
    super(parentID, agentID, skillProvider);
  }
}
