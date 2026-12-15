package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327784
 * @author Gregory Morse
 */
public class A327784 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327784() {
    super(true, p -> lcm(p) > sum(p));
  }
}
