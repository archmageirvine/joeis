package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;

/**
 * A230935 T(n,k)=Number of black-square subarrays of (n+2)X(k+2) 0..3 arrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230935 extends DiagonalColorings {

  /** Construct the sequence. */
  public A230935() {
    super(4, 2, Side.BLACK, Rule.PROPER);
  }
}
