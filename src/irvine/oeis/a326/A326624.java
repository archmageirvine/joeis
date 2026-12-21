package irvine.oeis.a326;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A326624 Heinz numbers of non-constant integer partitions whose geometric mean is an integer.
 * @author Gregory Morse
 */
public class A326624 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A326624() {
    super(false, p -> p[0] != p[p.length - 1] && A326623.integralMean(p));
  }
}
