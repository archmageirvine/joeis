package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230968 T(n,k) = Number of n X k 0..3 arrays x(i,j) with each element horizontally, vertically, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230968 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230968() {
    super(4, Moves.KING, Rule.BOTH, false);
  }
}
