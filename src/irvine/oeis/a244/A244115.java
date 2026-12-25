package irvine.oeis.a244;

import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A244115 Decimal expansion of -zeta'(3) (the first derivative of the zeta function at 3).
 * @author Gregory Morse
 */
public class A244115 extends DecimalExpansionSequence {
  /** Construct the sequence. */
  public A244115() {
    super(0, CrFunctions.ZETA_PRIME.cr(3).negate());
  }
}
