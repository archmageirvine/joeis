package irvine.oeis.a090;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A090331 Largest proper divisor of n that is also a prefix of n in binary.
 * @author Gregory Morse
 */
public class A090331 extends LambdaSequence {

  /** Construct the sequence. */
  public A090331() {
    super(2, n -> DivisorDigitFunctions.largestPrefix(n));
  }
}
