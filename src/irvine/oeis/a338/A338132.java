package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a337.A337802;

/**
 * A338132 List of lengths of subsequences of the characteristic function of those primes for which the minimum cyclic self-convolution is 1. Also n such that A337802(n)=1.
 * @author Gregory Morse
 */
public class A338132 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338132() {
    super(1, 1, new A337802(), 1);
  }
}
