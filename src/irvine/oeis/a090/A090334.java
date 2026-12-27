package irvine.oeis.a090;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A090334 Numbers with at least one divisor &gt;1 that is a prefix of another divisor in binary representation.
 * @author Gregory Morse
 */
public class A090334 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A090334() {
    super(1, 1, n -> DivisorDigitFunctions.prefixCount(n, false) != 0);
  }
}
