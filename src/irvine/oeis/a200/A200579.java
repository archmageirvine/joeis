package irvine.oeis.a200;

import irvine.oeis.NeighborResidueArray;

/**
 * A200579
 * @author Gregory Morse
 */
public class A200579 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A200579() {
    super(3, 3, Rule.UNEQUAL_CENTER_AVERAGE, 1);
  }
}
