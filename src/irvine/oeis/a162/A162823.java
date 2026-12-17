package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162823 Positive numbers k such that 42*k/(42-k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162823 extends FiniteSequence {

  /** Construct the sequence. */
  public A162823() {
    super(1, FINITE, IntegralQuotients.row(42, 1, true));
  }
}
