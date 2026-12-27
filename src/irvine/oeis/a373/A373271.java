package irvine.oeis.a373;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A373271 a(n) = sum for all integer partitions of n of the number of distinct multiplicities in each partition.
 * @author Gregory Morse
 */
public class A373271 extends RowSumSequence {

  /** Construct the sequence. */
  public A373271() {
    super(1, new A373270());
  }
}
