package irvine.oeis.a218;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OddGapPartitionCounts;

/**
 * A218355 Number of partitions into distinct parts where all differences between consecutive parts are odd and the minimal part is even.
 * @author Gregory Morse
 */
public class A218355 extends LambdaSequence {

  /** Construct the sequence. */
  public A218355() {
    super(0, new OddGapPartitionCounts(2)::a);
  }
}
