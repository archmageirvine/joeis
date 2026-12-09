package irvine.oeis.a181;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A181339 Largest entry in a 2-composition of n, summed over all 2-compositions of n. A 2-composition of n is a nonnegative matrix with two rows, such that each column has at least one nonzero entry and whose entries sum up to n.
 * @author Gregory Morse
 */
public class A181339 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A181339() {
    super(1, new A181338());
  }
}
