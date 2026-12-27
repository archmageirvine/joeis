package irvine.oeis.a399;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A399740 The sum of the unitary divisors d of n such that n/d is a perfect power (A001597).
 * @author Gregory Morse
 */
public class A399740 extends LambdaSequence {

  /** Construct the sequence. */
  public A399740() {
    super(1, n -> DivisorPairFunctions.perfectPower(n, 0));
  }
}
