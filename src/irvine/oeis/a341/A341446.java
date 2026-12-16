package irvine.oeis.a341;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A341446 Heinz numbers of integer partitions whose only odd part is the smallest.
 * @author Gregory Morse
 */
public class A341446 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A341446() {
    super(false, p -> odd(p) == 1 && (p[p.length - 1] & 1) != 0);
  }
}
