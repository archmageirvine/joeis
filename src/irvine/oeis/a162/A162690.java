package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162690 Strictly positive numbers k such that 20*k/(20+k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162690 extends FiniteSequence {

  /** Construct the sequence. */
  public A162690() {
    super(1, FINITE, IntegralQuotients.row(20, 1, false));
  }
}
