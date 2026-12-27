package irvine.oeis.a143;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A143264 A positive integer n is included if the binary representation of the number of divisors of n does not occur anywhere in the binary representation of n.
 * @author Gregory Morse
 */
public class A143264 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A143264() {
    super(1, 1, n -> DivisorDigitFunctions.divisorCountOccurrences(n) == 0);
  }
}
