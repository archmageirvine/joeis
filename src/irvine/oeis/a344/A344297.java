package irvine.oeis.a344;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A344297 Heinz numbers of integer partitions of even numbers with no part greater than 3.
 * @author Gregory Morse
 */
public class A344297 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A344297() {
    super(true, p -> p[0] <= 3 && (sum(p) & 1) == 0);
  }
}
