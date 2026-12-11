package irvine.oeis.a369;

import irvine.oeis.a000.A000041;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A369697 Number of unordered pairs (p,q) of distinct partitions of n such that the set of parts in q is equal to the set of parts in p.
 * @author Gregory Morse
 */
public class A369697 extends PairTransformSequence {

  /** Construct the sequence. */
  public A369697() {
    super(0, new A369695(), new A000041(), (n, u, v) -> u.subtract(v).divide2());
  }
}
