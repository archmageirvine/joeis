package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;

/**
 * A230337 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230337 extends NeighborColorArrays {

  /** Construct the sequence. */
  public A230337() {
    super(3, Moves.TRIANGULAR, Rule.SUCCESSOR, false);
  }
}
