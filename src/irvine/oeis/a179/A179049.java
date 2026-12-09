package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OddGapPartitionCounts;

/**
 * A179049 Odd-even partitions: number of partitions into distinct parts where all differences between consecutive parts are odd and the minimal part is odd.
 * parts are odd and the minimal part is odd.
 * @author Gregory Morse
 */
public class A179049 extends LambdaSequence {

  /** Construct the sequence. */
  public A179049() {
    super(0, new OddGapPartitionCounts(1)::a, 1);
  }
}
