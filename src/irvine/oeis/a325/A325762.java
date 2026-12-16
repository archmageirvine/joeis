package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325762 Heinz numbers of integer partitions with no part greater than the number of ones.
 * @author Gregory Morse
 */
public class A325762 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325762() {
    super(true, p -> p[0] <= Arrays.stream(p).filter(v -> v == 1).count());
  }
}
