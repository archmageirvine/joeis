package irvine.oeis.a352;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A352826 Heinz numbers of integer partitions y without a fixed point y(i) = i. Such a fixed point is unique if it exists.
 * @author Gregory Morse
 */
public class A352826 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A352826() {
    super(true, p -> !fixed(p));
  }
}
