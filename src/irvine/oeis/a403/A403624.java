package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A403624 Numbers k such that the greatest common divisor of the exponents of the highest powers of 2 and 3 dividing k is greater than 1.
 * @author Gregory Morse
 */
public class A403624 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A403624() {
    super(1, 1, n -> Functions.GCD.i(Functions.VALUATION.i(n, 2), Functions.VALUATION.i(n, 3)) > 1);
  }
}
