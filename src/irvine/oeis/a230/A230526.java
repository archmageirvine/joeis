package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230526 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally, vertically, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230526 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230526() {
    super(3, Moves.KING, Rule.SUCCESSOR, false);
  }
}
