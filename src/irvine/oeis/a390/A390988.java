package irvine.oeis.a390;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A390988 Numbers k &gt; 1 such that the least prime index of k plus the greatest prime index of k is odd.
 * @author Gregory Morse
 */
public class A390988 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A390988() {
    super(false, p -> ((p[0] ^ p[p.length - 1]) & 1) != 0);
  }
}
