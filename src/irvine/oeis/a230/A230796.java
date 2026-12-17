package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;

/**
 * A230796 T(n,k)=Number of (n+3)X(k+3) 0..3 arrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230796 extends DiagonalColorings {

  /** Construct the sequence. */
  public A230796() {
    super(4, 3, Side.BOTH, Rule.CYCLIC);
  }
}
