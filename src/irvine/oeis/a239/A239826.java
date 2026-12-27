package irvine.oeis.a239;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A239826 Sum of divisors of n that are also suffixes of n in binary representation.
 * @author Gregory Morse
 */
public class A239826 extends LambdaSequence {

  /** Construct the sequence. */
  public A239826() {
    super(1, n -> DivisorDigitFunctions.suffixSum(n));
  }
}
