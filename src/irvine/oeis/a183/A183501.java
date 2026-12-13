package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;

/**
 * A183501 T(n,k)=Half the number of nXk 0..2 arrays with no element equal to the sum mod 3 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A183501 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A183501() {
    super(3, 3, Rule.UNEQUAL_CROSS, 2);
  }
}
