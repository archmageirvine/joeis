package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A336068 Numbers k such that the exponent of the highest power of 3 dividing k (A007949) is a divisor of k.
 * @author Gregory Morse
 */
public class A336068 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A336068() {
    super(1, 3, 3, k -> k % Functions.VALUATION.l(k, 3) == 0);
  }
}
