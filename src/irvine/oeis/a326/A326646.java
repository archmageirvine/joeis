package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326646 Heinz numbers of non-constant integer partitions whose mean and geometric mean are both integers.
 * @author Gregory Morse
 */
public class A326646 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326646() {
    super(false, p -> p[0] != p[p.length - 1] && sum(p) % p.length == 0 && A326623.integralMean(p));
  }
}
