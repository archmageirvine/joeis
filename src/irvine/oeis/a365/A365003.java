package irvine.oeis.a365;

import java.util.Arrays;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A365003 Heinz numbers of integer partitions where the sum of all parts is twice the sum of distinct parts.
 * @author Gregory Morse
 */
public class A365003 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A365003() {
    super(true, p -> sum(p) == 2L * Arrays.stream(p).distinct().asLongStream().sum());
  }
}
