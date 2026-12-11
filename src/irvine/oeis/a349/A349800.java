package irvine.oeis.a349;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A349800 Number of integer compositions of n that are weakly alternating and have at least two adjacent equal parts.
 * @author Gregory Morse
 */
public class A349800 extends PairTransformSequence {

  /** Construct the sequence. */
  public A349800() {
    super(0, new A349052(), new A349052(false), (n, u, v) -> u.subtract(v));
  }
}
