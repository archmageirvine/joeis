package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A403625 Numbers k such that the exponents of the highest powers of 2 and 3 dividing k are not coprime.
 * @author Gregory Morse
 */
public class A403625 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A403625() {
    super(1, 1, n -> Functions.GCD.i(Functions.VALUATION.i(n, 2), Functions.VALUATION.i(n, 3)) != 1);
  }
}
