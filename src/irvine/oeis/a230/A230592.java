package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230592 T(n,k)=Number of nXk 0..5 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230592 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230592() {
    super(6, Moves.ORTHOGONAL, Rule.SUCCESSOR, false);
  }
}
