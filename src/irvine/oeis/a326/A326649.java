package irvine.oeis.a326;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A326649 Total number of colors in all colored integer partitions of n using all colors of an initial interval of the color palette such that each block of part i with multiplicity j has a pattern of i*j distinct colors in increasing order.
 * @author Gregory Morse
 */
public class A326649 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A326649() {
    super(0, new A326616());
  }
}
