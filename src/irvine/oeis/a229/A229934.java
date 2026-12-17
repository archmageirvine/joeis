package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A229934 T(n,k) = Number of n X k 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229934 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A229934() {
    super(3, Moves.TRIANGULAR, Rule.COMPLEMENT, false);
  }
}
