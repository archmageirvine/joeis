package irvine.oeis.a390;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A390093 Numbers k &gt; 1 such that the least prime index of k and the greatest prime index of k are both odd.
 * @author Gregory Morse
 */
public class A390093 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A390093() {
    super(false, p -> (p[0] & p[p.length - 1] & 1) != 0);
  }
}
