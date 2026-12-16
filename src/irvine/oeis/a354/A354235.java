package irvine.oeis.a354;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A354235 Heinz numbers of integer partitions with at least one part divisible by 3.
 * @author Gregory Morse
 */
public class A354235 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A354235() {
    super(false, p -> Arrays.stream(p).anyMatch(v -> v % 3 == 0));
  }
}
