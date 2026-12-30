package irvine.oeis.a380;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A380519 Decimal expansion of least x&gt;1 so that Re(x^rho) has a local maximum, with rho as the first zeta zero.
 * @author Gregory Morse
 */
public class A380519 extends DecimalExpansionSequence {

  private static final CR T = new ZetaZero(1);

  /** Construct the sequence. */
  public A380519() {
    super(1, ComputableReals.SINGLETON.atan(T.multiply(2).inverse()).divide(T).exp());
  }
}
