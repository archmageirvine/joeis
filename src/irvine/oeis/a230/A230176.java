package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230176 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally, vertically, diagonally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230176 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230176() {
    super(3, Moves.KING, Rule.COMPLEMENT, false);
  }
}
