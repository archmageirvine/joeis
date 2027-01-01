package irvine.oeis.a404;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A404100 Decimal expansion of 2*zeta(3) - zeta(2).
 * @author Gregory Morse
 */
public class A404100 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A404100() {
    super(0, Zeta.zeta(3).multiply(2).subtract(Zeta.zeta(2)));
  }
}
