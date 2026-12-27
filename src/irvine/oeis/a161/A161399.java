package irvine.oeis.a161;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A161399 a(n) = the smallest divisor of n that contains the same number of (non-leading) 0's as n when both numbers are written in binary.
 * @author Gregory Morse
 */
public class A161399 extends LambdaSequence {

  /** Construct the sequence. */
  public A161399() {
    super(1, n -> DivisorDigitFunctions.matchingZeroCount(n));
  }
}
