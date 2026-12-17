package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230513 T(n,k)=Number of nXk 0..7 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 8, and upper left element zero.
 * @author Gregory Morse
 */
public class A230513 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230513() {
    super(8, Moves.ORTHOGONAL, Rule.SUCCESSOR, false);
  }
}
