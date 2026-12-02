package irvine.oeis.a279;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A279729 Sum of all the parts of the Goldbach partitions (p,q) of 2n such that all primes from p to q (inclusive) appear as a part in some Goldbach partition of p+q = 2n.
 * @author Gregory Morse
 */
public class A279729 extends PairTransformSequence {

  /** Construct the sequence. */
  public A279729() {
    super(1, new A279727(), new A279728(), (n, u, v) -> u.add(v));
  }
}
