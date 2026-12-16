package irvine.oeis.a352;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A352827 Heinz numbers of integer partitions y with a fixed point y(i) = i. Such a fixed point is unique if it exists.
 * @author Gregory Morse
 */
public class A352827 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A352827() {
    super(false, p -> fixed(p));
  }
}
