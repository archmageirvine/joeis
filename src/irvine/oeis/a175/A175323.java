package irvine.oeis.a175;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A175323 a(n) = the largest divisor of n that has only distinct run-lengths (among all runs both of 0's and of 1's) when written in binary.
 * @author Gregory Morse
 */
public class A175323 extends LambdaSequence {

  /** Construct the sequence. */
  public A175323() {
    super(1, n -> DivisorDigitFunctions.distinctRuns(n));
  }
}
