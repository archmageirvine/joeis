package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;

/**
 * A183508 T(n,k)=Number of nXk 0..3 arrays with no element equal to the sum mod 4 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A183508 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A183508() {
    super(4, 4, Rule.UNEQUAL_CROSS, 1);
  }
}
