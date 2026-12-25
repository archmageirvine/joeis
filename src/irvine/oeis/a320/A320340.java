package irvine.oeis.a320;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A320340 Heinz numbers of double-free integer partitions.
 * @author Gregory Morse
 */
public class A320340 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A320340() {
    super(true, p -> Arrays.stream(p).noneMatch(v -> contains(p, 2L * v)));
  }
}
