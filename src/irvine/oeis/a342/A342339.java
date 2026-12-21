package irvine.oeis.a342;

import java.util.stream.IntStream;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A342339 Heinz numbers of the integer partitions counted by A342337, which have all adjacent parts (x, y) satisfying either x = y or x = 2y.
 * @author Gregory Morse
 */
public class A342339 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A342339() {
    super(true, p -> IntStream.range(1, p.length).allMatch(k -> p[k - 1] == p[k] || p[k - 1] == 2L * p[k]));
  }
}
