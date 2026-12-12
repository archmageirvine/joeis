package irvine.oeis.a200;

import irvine.oeis.NeighborResidueArray;

/**
 * A200809
 * @author Gregory Morse
 */
public class A200809 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A200809() {
    super(3, 3, Rule.UNEQUAL_KING_CENTER_AVERAGE, 1);
  }
}
