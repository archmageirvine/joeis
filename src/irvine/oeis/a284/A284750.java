package irvine.oeis.a284;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A284750 a(n) = least k &gt; 0 such that k * n in factorial base representation contains only 0's and 1's.
 * @author Gregory Morse
 */
public class A284750 extends LambdaSequence {

  /** Construct the sequence. */
  public A284750() {
    super(1, n -> FactorialDigitArithmetic.binaryMultiple(Math.toIntExact(n)).divide(n));
  }
}
