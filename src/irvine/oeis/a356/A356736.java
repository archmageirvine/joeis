package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A356736 Heinz numbers of integer partitions with no neighborless parts.
 * @author Gregory Morse
 */
public class A356736 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A356736() {
    super(true, p -> Arrays.stream(p).allMatch(v -> contains(p, v - 1) || contains(p, v + 1L)));
  }
}
