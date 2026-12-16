package irvine.oeis.a307;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A307515 Heinz numbers of integer partitions with Durfee square of length &gt; 2.
 * @author Gregory Morse
 */
public class A307515 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A307515() {
    super(false, p -> p.length >= 3 && p[2] >= 3);
  }
}
