package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325097 Heinz numbers of integer partitions whose distinct parts have no binary carries.
 * @author Gregory Morse
 */
public class A325097 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325097() {
    super(true, p -> Arrays.stream(p).distinct().sum() == Arrays.stream(p).reduce(0, (a, b) -> a | b));
  }
}
