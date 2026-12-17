package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230686 T(n,k)=Number of nXk 0..6 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 7, and upper left element zero.
 * @author Gregory Morse
 */
public class A230686 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230686() {
    super(7, Moves.SLANTED, Rule.SUCCESSOR, false);
  }
}
