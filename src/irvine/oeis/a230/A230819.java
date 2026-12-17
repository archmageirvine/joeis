package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230819 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 3 and at least one element with value (x(i,j)-1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230819 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230819() {
    super(3, Moves.ORTHOGONAL, Rule.BOTH, false);
  }
}
