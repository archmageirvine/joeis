package irvine.oeis.a238;

import irvine.oeis.a015.A015716;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A238451 Triangle read by rows: T(n,k) is the number of k's in all partitions of n into an even number of distinct parts.
 * @author Gregory Morse
 */
public class A238451 extends PairTransformSequence {

  /** Construct the sequence. */
  public A238451() {
    super(1, new A015716(), new A238450(), (n, u, v) -> u.subtract(v));
  }
}
