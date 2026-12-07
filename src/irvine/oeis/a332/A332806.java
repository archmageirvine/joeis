package irvine.oeis.a332;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A332806 Permutation of primes, inverse of A108546.
 * @author Gregory Morse
 */
public class A332806 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A332806() {
    super(1, new A332808(), new A000040());
  }
}
