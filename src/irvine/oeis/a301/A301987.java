package irvine.oeis.a301;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A301987 Heinz numbers of integer partitions whose product is equal to their sum.
 * @author Gregory Morse
 */
public class A301987 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A301987() {
    super(false, p -> product(p) == sum(p));
  }
}
