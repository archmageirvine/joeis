package irvine.oeis.a328;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A328178 a(n) is the minimal value of the expression d XOR (n/d) where d runs through the divisors of n and XOR denotes the bitwise XOR operator.
 * @author Gregory Morse
 */
public class A328178 extends LambdaSequence {

  /** Construct the sequence. */
  public A328178() {
    super(1, n -> DivisorPairFunctions.bitwise(n, 2));
  }
}
