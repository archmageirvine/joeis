package irvine.oeis.a350;

import java.util.stream.IntStream;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A350845 Heinz numbers of integer partitions with at least two adjacent parts of quotient 2.
 * @author Gregory Morse
 */
public class A350845 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A350845() {
    super(false, p -> IntStream.range(1, p.length).anyMatch(i -> p[i - 1] == 2L * p[i]));
  }
}
