package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162820 Positive numbers n such that 60*n/(60+n) is an integer.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162820 extends FiniteSequence {

  /** Construct the sequence. */
  public A162820() {
    super(1, FINITE, IntegralQuotients.row(60, 1, false));
  }
}
