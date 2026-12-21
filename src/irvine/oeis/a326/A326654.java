package irvine.oeis.a326;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A326654 Number of colored integer partitions of n using all colors of an initial interval of the color palette such that each block of part i with multiplicity j has a pattern of i*j colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A326654 extends RowSumSequence {

  /** Construct the sequence. */
  public A326654() {
    super(0, new A326500());
  }
}
