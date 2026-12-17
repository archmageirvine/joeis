package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162819 Positive numbers n such that 48*n/(48+n) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162819 extends FiniteSequence {

  /** Construct the sequence. */
  public A162819() {
    super(1, FINITE, IntegralQuotients.row(48, 1, false));
  }
}
