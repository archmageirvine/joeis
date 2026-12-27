package irvine.oeis.a399;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A399748 The number of integers k from 1 to n such that gcd(n,k) is a perfect power (A001597).
 * @author Gregory Morse
 */
public class A399748 extends LambdaSequence {

  /** Construct the sequence. */
  public A399748() {
    super(1, n -> DivisorPairFunctions.perfectPower(n, 2));
  }
}
