package irvine.oeis.a316;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A316438 Heinz numbers of integer partitions whose product is strictly greater than the LCM of the parts.
 * @author Gregory Morse
 */
public class A316438 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316438() {
    super(false, p -> product(p) > lcm(p));
  }
}
