package irvine.oeis.a380;

import irvine.oeis.a001.A001222;
import irvine.oeis.a136.A136565;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A380958 Number of prime factors of n (with multiplicity) minus sum of distinct prime exponents of n.
 * @author Gregory Morse
 */
public class A380958 extends PairTransformSequence {

  /** Construct the sequence. */
  public A380958() {
    super(1, new A001222(), new A136565(), (n, u, v) -> u.subtract(v));
  }
}
