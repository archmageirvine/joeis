package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;

/**
 * A183501
 * @author Gregory Morse
 */
public class A183501 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A183501() {
    super(3, 3, Rule.UNEQUAL_CROSS, 2);
  }
}
