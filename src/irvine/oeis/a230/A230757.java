package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;

/**
 * A230757 T(n,k)=Number of (n+3)X(k+3) 0..2 arrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230757 extends DiagonalColorings {

  /** Construct the sequence. */
  public A230757() {
    super(3, 3, Side.BOTH, Rule.CYCLIC);
  }
}
