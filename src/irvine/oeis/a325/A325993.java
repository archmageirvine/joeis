package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325993 Heinz numbers of integer partitions such that not every orderless pair of distinct parts has a different product.
 * @author Gregory Morse
 */
public class A325993 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325993() {
    super(false, p -> A325991.repeated(p, (a, b) -> (long) a * b));
  }
}
