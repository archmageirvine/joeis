package irvine.oeis.a328;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A328177 a(n) is the minimal value of the expression d OR (n/d) where d runs through the divisors of n and OR denotes the bitwise OR operator.
 * @author Gregory Morse
 */
public class A328177 extends LambdaSequence {

  /** Construct the sequence. */
  public A328177() {
    super(1, n -> DivisorPairFunctions.bitwise(n, 1));
  }
}
