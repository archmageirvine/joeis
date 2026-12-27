package irvine.oeis.a143;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A143263 A positive integer k is included if the binary representation of the number of divisors of k occurs in the binary representation of k at least once.
 * @author Gregory Morse
 */
public class A143263 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A143263() {
    super(1, 1, n -> DivisorDigitFunctions.divisorCountOccurrences(n) > 0);
  }
}
