package irvine.oeis.a346;

import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A346289 Decimal expansion of the length of first, and largest, gap between nontrivial zeta zeros.
 * @author Gregory Morse
 */
public class A346289 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A346289() {
    super(1, new ZetaZero(2).subtract(new ZetaZero(1)));
  }
}
