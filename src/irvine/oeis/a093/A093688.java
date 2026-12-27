package irvine.oeis.a093;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A093688 Numbers m such that all divisors of m, excluding the divisor 1, have an even number of 1's in their binary expansions.
 * @author Gregory Morse
 */
public class A093688 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A093688() {
    super(1, 1, n -> DivisorDigitFunctions.allEvenWeight(n));
  }
}
