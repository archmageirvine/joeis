package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A231063 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231063 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A231063() {
    super(4, Moves.ORTHOGONAL, Rule.SUCCESSOR, true);
  }
}
