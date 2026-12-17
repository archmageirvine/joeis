package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A229847 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally or vertically next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229847 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A229847() {
    super(3, Moves.ORTHOGONAL, Rule.COMPLEMENT, false);
  }
}
