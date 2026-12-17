package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162826 Positive numbers n such that 2*60*n/(60+n) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162826 extends FiniteSequence {

  /** Construct the sequence. */
  public A162826() {
    super(1, FINITE, IntegralQuotients.row(60, 2, false));
  }
}
