package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325100 Heinz numbers of strict integer partitions with no binary carries.
 * @author Gregory Morse
 */
public class A325100 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325100() {
    super(true, p -> sum(p) == Arrays.stream(p).reduce(0, (a, b) -> a | b));
  }
}
