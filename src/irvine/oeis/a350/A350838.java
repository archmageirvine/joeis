package irvine.oeis.a350;

import java.util.stream.IntStream;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350838 Heinz numbers of partitions with no adjacent parts of quotient 2.
 * @author Gregory Morse
 */
public class A350838 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350838() {
    super(true, p -> IntStream.range(1, p.length).noneMatch(k -> p[k - 1] == 2L * p[k]));
  }
}
