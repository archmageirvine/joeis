package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162828 Positive numbers n such that 2*90*n/(90+n) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162828 extends FiniteSequence {

  /** Construct the sequence. */
  public A162828() {
    super(1, FINITE, IntegralQuotients.row(90, 2, false));
  }
}
