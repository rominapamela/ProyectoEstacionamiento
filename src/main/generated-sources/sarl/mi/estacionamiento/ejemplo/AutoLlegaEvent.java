package mi.estacionamiento.ejemplo;

import io.sarl.lang.core.Event;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticEventConstructor;
import io.sarl.lang.core.annotation.SyntheticMember;
import org.eclipse.xtext.xbase.lib.Pure;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;
import org.eclipse.xtext.xbase.lib.util.ToStringBuilder;

@SarlSpecification("0.15")
@SarlElementType(15)
@XbaseGenerated
@SuppressWarnings("all")
public class AutoLlegaEvent extends Event {
  public int puertaId;

  @SyntheticMember
  @SyntheticEventConstructor
  public AutoLlegaEvent() {
    super();
  }

  @SyntheticMember
  @SyntheticEventConstructor
  public AutoLlegaEvent(final int puertaId) {
    super();
    this.puertaId = puertaId;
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
    AutoLlegaEvent other = (AutoLlegaEvent) obj;
    if (other.puertaId != this.puertaId)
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
    return result;
  }

  /**
   * Returns a String representation of the AutoLlegaEvent event's attributes only.
   */
  @SyntheticMember
  @Pure
  protected void toString(final ToStringBuilder builder) {
    super.toString(builder);
    builder.add("puertaId", this.puertaId);
  }

  @SyntheticMember
  private static final long serialVersionUID = 1973827351L;
}
