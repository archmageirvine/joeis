package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;

/**
 * A183508
 * @author Gregory Morse
 */
public class A183508 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A183508() {
    super(4, 4, Rule.UNEQUAL_CROSS, 1);
  }
}
