package irvine.oeis.a300;

import java.util.Arrays;

import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A300351 Triangle whose n-th row lists in order all Heinz numbers of integer partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A300351 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A300351() {
    super(1, Order.HEINZ, 0, 1, p -> Arrays.stream(p).allMatch(v -> (v & 1) != 0));
  }
}
