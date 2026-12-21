package irvine.oeis.a114;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A114875 Decimal expansion of -zeta'(1/2).
 * @author Gregory Morse
 */
public class A114875 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A114875() {
    super(1, CrFunctions.ZETA_PRIME.cr(CR.HALF).negate());
  }
}
