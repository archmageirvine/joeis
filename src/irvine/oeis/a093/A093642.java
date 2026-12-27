package irvine.oeis.a093;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A093642 Numbers not containing all divisors in their binary representation.
 * @author Gregory Morse
 */
public class A093642 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A093642() {
    super(1, 1, n -> !DivisorDigitFunctions.containsAll(n));
  }
}
