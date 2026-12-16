package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325038 Heinz numbers of integer partitions whose sum of parts is greater than their product.
 * @author Gregory Morse
 */
public class A325038 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325038() {
    super(false, p -> product(p) < sum(p));
  }
}
