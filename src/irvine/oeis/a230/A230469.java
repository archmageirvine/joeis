package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230469 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230469 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230469() {
    super(3, Moves.HORIZONTAL_DIAGONALS, Rule.SUCCESSOR, false);
  }
}
