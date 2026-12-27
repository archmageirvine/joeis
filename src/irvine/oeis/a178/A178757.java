package irvine.oeis.a178;

import irvine.oeis.LeastLambdaSequence;

/**
 * A178757 Smallest k such that k*n has an odd number of 1's in its base-2 expansion.
 * @author Gregory Morse
 */
public class A178757 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A178757() {
    super(1, (n, k) -> (Long.bitCount((long) n * k) & 1) != 0, 1, ONE);
  }
}
