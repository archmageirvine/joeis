package irvine.oeis.a327;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A327118 Total number of colors in all colored integer partitions of n using all colors of an initial color palette such that a color pattern for part i has i distinct colors in increasing order.
 * @author Gregory Morse
 */
public class A327118 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A327118() {
    super(0, new A327117());
  }
}
