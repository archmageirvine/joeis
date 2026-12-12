package irvine.oeis.a378;

import irvine.oeis.a000.A000203;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A378549 Sum of divisors d of n such that n/d is not an odd number with an even number of prime factors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A378549 extends PairTransformSequence {

  /** Construct the sequence. */
  public A378549() {
    super(1, new A000203(), new A378548(), (n, u, v) -> u.subtract(v));
  }
}
