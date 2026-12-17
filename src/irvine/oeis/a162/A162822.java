package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162822 Positive numbers k such that 36*k/(36-k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162822 extends FiniteSequence {

  /** Construct the sequence. */
  public A162822() {
    super(1, FINITE, IntegralQuotients.row(36, 1, true));
  }
}
