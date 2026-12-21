package irvine.oeis.a327;

import irvine.oeis.a326.A326914;
import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A327115 Total number of colors used in all colored integer partitions of n using all colors of an initial interval of the color palette such that all parts have different color patterns and a pattern for part i has i distinct colors in increasing order.
 * @author Gregory Morse
 */
public class A327115 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A327115() {
    super(0, new A326914());
  }
}
