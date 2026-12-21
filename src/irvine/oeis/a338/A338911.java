package irvine.oeis.a338;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A338911 Numbers of the form prime(x) * prime(y) where x and y are both even.
 * @author Gregory Morse
 */
public class A338911 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A338911() {
    super(false, p -> p.length == 2 && ((p[0] | p[1]) & 1) == 0);
  }
}
