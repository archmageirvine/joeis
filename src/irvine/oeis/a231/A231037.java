package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A231037 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3 and at least one element with value (x(i,j)-1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A231037 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A231037() {
    super(3, Moves.HORIZONTAL_DIAGONALS, Rule.BOTH, false);
  }
}
