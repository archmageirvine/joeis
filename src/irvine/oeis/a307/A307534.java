package irvine.oeis.a307;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A307534 Heinz numbers of strict integer partitions with 3 parts, all of which are odd.
 * @author Gregory Morse
 */
public class A307534 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A307534() {
    super(false, p -> p.length == 3 && distinct(p) && odd(p) == 3);
  }
}
