package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162824 Positive numbers k such that 48*k/(48-k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162824 extends FiniteSequence {

  /** Construct the sequence. */
  public A162824() {
    super(1, FINITE, IntegralQuotients.row(48, 1, true));
  }
}
