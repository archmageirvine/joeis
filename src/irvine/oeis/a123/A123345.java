package irvine.oeis.a123;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A123345 Numbers containing all divisors in their binary representation.
 * @author Gregory Morse
 */
public class A123345 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A123345() {
    super(1, 1, n -> DivisorDigitFunctions.containsAll(n));
  }
}
