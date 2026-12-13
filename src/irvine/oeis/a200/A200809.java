package irvine.oeis.a200;

import irvine.oeis.NeighborResidueArray;

/**
 * A200809 T(n,k) = Number of n X k 0..2 arrays with no average of any element and its diagonal, antidiagonal, horizontal and vertical neighbors equal to one.
 * @author Gregory Morse
 */
public class A200809 extends NeighborResidueArray {

  /** Construct the sequence. */
  public A200809() {
    super(3, 3, Rule.UNEQUAL_KING_CENTER_AVERAGE, 1);
  }
}
