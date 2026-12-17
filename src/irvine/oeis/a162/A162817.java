package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162817 Positive numbers n such that 40*n/(40+n) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162817 extends FiniteSequence {

  /** Construct the sequence. */
  public A162817() {
    super(1, FINITE, IntegralQuotients.row(40, 1, false));
  }
}
