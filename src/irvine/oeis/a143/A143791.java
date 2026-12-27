package irvine.oeis.a143;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A143791 A positive integer k is included if no prime divisor p of k, when p is represented in binary, occurs within k represented in binary.
 * @author Gregory Morse
 */
public class A143791 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A143791() {
    super(1, 1, n -> DivisorDigitFunctions.primeSubstringCount(n) == 0);
  }
}
