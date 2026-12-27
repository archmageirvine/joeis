package irvine.oeis.a328;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A328176 a(n) is the maximal value of the expression d AND (n/d) where d runs through the divisors of n and AND denotes the bitwise AND operator.
 * @author Gregory Morse
 */
public class A328176 extends LambdaSequence {

  /** Construct the sequence. */
  public A328176() {
    super(1, n -> DivisorPairFunctions.bitwise(n, 0));
  }
}
