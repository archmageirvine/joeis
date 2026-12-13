package irvine.oeis.a200;

import irvine.oeis.NeighborResidueArray;

/**
 * A200579 T(n,k)=Number of nXk 0..2 arrays with no average of any element and its horizontal and vertical neighbors equal to one.
 * @author Gregory Morse
 */
public class A200579 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A200579() {
    super(3, 3, Rule.UNEQUAL_CENTER_AVERAGE, 1);
  }
}
