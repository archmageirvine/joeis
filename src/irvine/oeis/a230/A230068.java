package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;

/**
 * A230068 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230068 extends DiagonalColorings {

  /** Construct the sequence. */
  public A230068() {
    super(3, 0, Side.BOTH, Rule.COMPLEMENT);
  }
}
