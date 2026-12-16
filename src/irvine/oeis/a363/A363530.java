package irvine.oeis.a363;

import java.util.stream.IntStream;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A363530 Heinz numbers of integer partitions such that 3*(sum) = (weighted sum).
 * @author Gregory Morse
 */
public class A363530 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A363530() {
    super(true, p -> 3 * sum(p) == IntStream.range(0, p.length).mapToLong(i -> (long) (p.length - i) * p[i]).sum());
  }
}
