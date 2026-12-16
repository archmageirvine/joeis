package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325040 Heinz numbers of integer partitions with the same product of parts as their conjugate.
 * @author Gregory Morse
 */
public class A325040 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325040() {
    super(true, p -> equalProducts(p));
  }
}
