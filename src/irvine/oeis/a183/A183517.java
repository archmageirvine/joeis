package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;

/**
 * A183517 T(n,k)=Number of nXk binary arrays with each element equal to either the sum mod 2 of its horizontal and vertical neighbors or the sum mod 2 of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A183517 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A183517() {
    super(2, 2, Rule.EQUAL_CROSS_OR_DIAGONAL, 1);
  }
}
