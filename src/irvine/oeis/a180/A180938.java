package irvine.oeis.a180;

import irvine.oeis.LeastLambdaSequence;

/**
 * A180938 Smallest k such that k*n has an even number of 1's in its base-2 expansion.
 * @author Gregory Morse
 */
public class A180938 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A180938() {
    super(1, (n, k) -> (Long.bitCount((long) n * k) & 1) == 0, 1, ONE);
  }
}
