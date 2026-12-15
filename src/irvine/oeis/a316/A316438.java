package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316438
 * @author Gregory Morse
 */
public class A316438 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316438() {
    super(false, p -> product(p) > lcm(p));
  }
}
