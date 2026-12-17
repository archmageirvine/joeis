package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230831 T(n,k)=Number of nXk 0..3 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230831 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230831() {
    super(4, Moves.TRIANGULAR, Rule.BOTH, true);
  }
}
