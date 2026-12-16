package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A356237 Heinz numbers of integer partitions with a neighborless singleton.
 * @author Gregory Morse
 */
public class A356237 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A356237() {
    super(false, p -> Arrays.stream(p).anyMatch(v -> !contains(p, v - 1) && !contains(p, v + 1L) && Arrays.stream(p).filter(k -> k == v).count() == 1));
  }
}
