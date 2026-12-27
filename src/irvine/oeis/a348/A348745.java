package irvine.oeis.a348;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A348745 Bijection from primes to {1} U primes, a left inverse of A348744.
 * @author Gregory Morse
 */
public class A348745 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A348745() {
    super(1, new A348747(), new A000040());
  }
}
