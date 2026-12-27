package irvine.oeis.a399;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A399747 The sum of divisors d of n such that n/d is a perfect power (A001597).
 * @author Gregory Morse
 */
public class A399747 extends LambdaSequence {

  /** Construct the sequence. */
  public A399747() {
    super(1, n -> DivisorPairFunctions.perfectPower(n, 1));
  }
}
