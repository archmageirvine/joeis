package irvine.oeis.a300;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A300272 Sorted list of Heinz numbers of odd partitions.
 * @author Gregory Morse
 */
public class A300272 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A300272() {
    super(false, p -> (p.length & 1) != 0 && Arrays.stream(p).allMatch(v -> (v & 1) != 0));
  }
}
