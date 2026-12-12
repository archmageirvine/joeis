package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;

/**
 * A183517
 * @author Gregory Morse
 */
public class A183517 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A183517() {
    super(2, 2, Rule.EQUAL_CROSS_OR_DIAGONAL, 1);
  }
}
