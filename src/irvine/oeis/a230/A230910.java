package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230910 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230910 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230910() {
    super(4, Moves.TRIANGULAR, Rule.SUCCESSOR, true);
  }
}
