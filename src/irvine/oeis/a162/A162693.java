package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162693 Strictly positive numbers k such that 30*k/(30+k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162693 extends FiniteSequence {

  /** Construct the sequence. */
  public A162693() {
    super(1, FINITE, IntegralQuotients.row(30, 1, false));
  }
}
