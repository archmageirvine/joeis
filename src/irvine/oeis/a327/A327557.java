package irvine.oeis.a327;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A327557 Total number of colors in all colored integer partitions of n using all colors of an initial interval of the color palette such that all parts have different color patterns and a pattern for part i has i colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A327557 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A327557() {
    super(0, new A327116());
  }
}
