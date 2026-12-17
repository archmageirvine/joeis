package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162688 Strictly positive numbers k such that 12*k/(12+k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162688 extends FiniteSequence {

  /** Construct the sequence. */
  public A162688() {
    super(1, FINITE, IntegralQuotients.row(12, 1, false));
  }
}
