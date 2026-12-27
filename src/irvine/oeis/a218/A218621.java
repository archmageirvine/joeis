package irvine.oeis.a218;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A218621 a(n) = unique divisor d of n such that d + (n/d - 1)/2 is minimal and integral.
 * @author Gregory Morse
 */
public class A218621 extends LambdaSequence {

  /** Construct the sequence. */
  public A218621() {
    super(1, n -> DivisorPairFunctions.minimizingDivisor(n));
  }
}
