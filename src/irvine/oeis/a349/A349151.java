package irvine.oeis.a349;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A349151 Heinz numbers of integer partitions with alternating sum &lt;= 1.
 * @author Gregory Morse
 */
public class A349151 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A349151() {
    super(true, p -> alternating(p) <= 1);
  }
}
