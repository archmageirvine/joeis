package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162692 Strictly positive numbers k such that 28*k/(28+k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162692 extends FiniteSequence {

  /** Construct the sequence. */
  public A162692() {
    super(1, FINITE, IntegralQuotients.row(28, 1, false));
  }
}
