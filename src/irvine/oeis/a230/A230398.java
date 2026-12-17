package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230398 T(n,k)=Number of nXk 0..4 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230398 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230398() {
    super(5, Moves.ORTHOGONAL, Rule.SUCCESSOR, false);
  }
}
