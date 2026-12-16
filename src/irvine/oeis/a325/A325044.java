package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325044 Heinz numbers of integer partitions whose sum of parts is greater than or equal to their product.
 * @author Gregory Morse
 */
public class A325044 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325044() {
    super(false, p -> sum(p) >= product(p));
  }
}
