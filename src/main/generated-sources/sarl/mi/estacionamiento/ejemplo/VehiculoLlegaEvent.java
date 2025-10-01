package mi.estacionamiento.ejemplo;

import io.sarl.lang.core.Event;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticEventConstructor;
import io.sarl.lang.core.annotation.SyntheticMember;
import java.util.Objects;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;
import org.eclipse.xtext.xbase.lib.util.ToStringBuilder;

@SarlSpecification("0.15")
@SarlElementType(15)
@XbaseGenerated
@SuppressWarnings("all")
public class VehiculoLlegaEvent extends Event {
  public int puertaId;

  public String tipoVehiculo;

  @SyntheticMember
  @SyntheticEventConstructor
  public VehiculoLlegaEvent() {
    super();
  }

  @SyntheticMember
  @SyntheticEventConstructor
  public VehiculoLlegaEvent(final int puertaId) {
    super();
    this.puertaId = puertaId;
  }

  @SyntheticMember
  @SyntheticEventConstructor
  public VehiculoLlegaEvent(final String tipoVehiculo) {
    super();
    this.tipoVehiculo = tipoVehiculo;
  }

  @SyntheticMember
  @SyntheticEventConstructor
  public VehiculoLlegaEvent(final int puertaId, final String tipoVehiculo) {
    super();
    this.puertaId = puertaId;
    this.tipoVehiculo = tipoVehiculo;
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
    VehiculoLlegaEvent other = (VehiculoLlegaEvent) obj;
    if (other.puertaId != this.puertaId)
      return false;
    if (!Objects.equals(this.tipoVehiculo, other.tipoVehiculo))
      return false;
    return super.equals(obj);
  }

  @Override
  @Pure
  @SyntheticMember
  public int hashCode() {
    int result = super.hashCode();
    final int prime = 31;
    result = prime * result + Integer.hashCode(this.puertaId);
    result = prime * result + Objects.hashCode(this.tipoVehiculo);
    return result;
  }

  /**
   * Returns a String representation of the VehiculoLlegaEvent event's attributes only.
   */
  @SyntheticMember
  @Pure
  protected void toString(final ToStringBuilder builder) {
    super.toString(builder);
    builder.add("puertaId", this.puertaId);
    builder.add("tipoVehiculo", this.tipoVehiculo);
  }

  @SyntheticMember
  private static final long serialVersionUID = 4041681461L;
}
