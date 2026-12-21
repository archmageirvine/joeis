package irvine.oeis.a326;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A326656 Total number of colors in all colored integer partitions of n using all colors of an initial interval of the color palette such that each block of part i with multiplicity j has a pattern of i*j colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A326656 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A326656() {
    super(0, new A326500());
  }
}
