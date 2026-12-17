package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162829 Positive numbers n such that 2*120*n/(120+n) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162829 extends FiniteSequence {

  /** Construct the sequence. */
  public A162829() {
    super(1, FINITE, IntegralQuotients.row(120, 2, false));
  }
}
