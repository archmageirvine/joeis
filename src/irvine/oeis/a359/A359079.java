package irvine.oeis.a359;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A359079 a(n) is the sum of the divisors d of 2*n such that the binary expansions of d and 2*n have no common 1-bit.
 * @author Gregory Morse
 */
public class A359079 extends LambdaSequence {

  /** Construct the sequence. */
  public A359079() {
    super(1, n -> DivisorDigitFunctions.disjointBits(n, 1));
  }
}
