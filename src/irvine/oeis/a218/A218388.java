package irvine.oeis.a218;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A218388 Bitwise OR of all divisors of n.
 * @author Gregory Morse
 */
public class A218388 extends LambdaSequence {

  /** Construct the sequence. */
  public A218388() {
    super(1, n -> DivisorPairFunctions.bitwise(n, 3));
  }
}
