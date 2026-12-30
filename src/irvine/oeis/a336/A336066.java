package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A336066 Numbers k such that the exponent of the highest power of 2 dividing k (A007814) is a divisor of k.
 * @author Gregory Morse
 */
public class A336066 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336066() {
    super(1, 2, 2, k -> k % Functions.VALUATION.l(k, 2) == 0);
  }
}
