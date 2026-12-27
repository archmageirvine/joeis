package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A132077 Numbers having in decimal representation exactly the same number of distinct digits as number of divisors.
 * @author Gregory Morse
 */
public class A132077 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A132077() {
    super(1, n -> Functions.SIGMA0.l(n) == Functions.DISTINCT_DIGIT_COUNT.i(10, n));
  }
}
