package irvine.oeis.a327;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A327776
 * @author Gregory Morse
 */
public class A327776 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A327776() {
    super(false, p -> lcm(p) < sum(p));
  }
}
