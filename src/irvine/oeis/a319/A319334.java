package irvine.oeis.a319;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A319334 Nonprime Heinz numbers of integer partitions whose sum is equal to their LCM.
 * @author Gregory Morse
 */
public class A319334 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A319334() {
    super(false, p -> p.length > 1 && sum(p) == lcm(p));
  }
}
