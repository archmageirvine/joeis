package irvine.oeis.a261;

import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A261506 Decimal expansion of -zeta'(4).
 * @author Gregory Morse
 */
public class A261506 extends DecimalExpansionSequence {
  /** Construct the sequence. */
  public A261506() {
    super(0, CrFunctions.ZETA_PRIME.cr(4).negate());
  }
}
