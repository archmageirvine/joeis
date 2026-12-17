package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A231246 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231246 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A231246() {
    super(4, Moves.HORIZONTAL_DIAGONALS, Rule.SUCCESSOR, true);
  }
}
