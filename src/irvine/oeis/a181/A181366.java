package irvine.oeis.a181;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A181366 Least entry in a 2-composition of n, summed over all 2-compositions of n. A 2-composition of n is a nonnegative matrix with two rows, such that each column has at least one nonzero entry and whose entries sum up to n.
 * @author Gregory Morse
 */
public class A181366 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A181366() {
    super(1, new A181365());
  }
}
