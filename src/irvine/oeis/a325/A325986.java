package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325986 Heinz numbers of complete strict integer partitions.
 * @author Gregory Morse
 */
public class A325986 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325986() {
    super(true, p -> distinct(p) && A325781.complete(p));
  }
}
