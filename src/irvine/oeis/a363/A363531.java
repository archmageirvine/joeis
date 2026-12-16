package irvine.oeis.a363;

import java.util.stream.IntStream;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A363531 Heinz numbers of integer partitions such that 3*(sum) = (reverse-weighted sum).
 * @author Gregory Morse
 */
public class A363531 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A363531() {
    super(true, p -> 3 * sum(p) == IntStream.range(0, p.length).mapToLong(i -> (i + 1L) * p[i]).sum());
  }
}
