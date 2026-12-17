package irvine.oeis.a162;

import irvine.oeis.FiniteSequence;
import irvine.oeis.triangle.IntegralQuotients;

/**
 * A162825 Positive numbers k such that 60*k/(60-k) are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162825 extends FiniteSequence {

  /** Construct the sequence. */
  public A162825() {
    super(1, FINITE, IntegralQuotients.row(60, 1, true));
  }
}
