package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230899 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230899 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230899() {
    super(4, Moves.ORTHOGONAL, Rule.BOTH, true);
  }
}
