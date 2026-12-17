package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;

/**
 * A230949 T(n,k)=Number of (n+3)X(k+3) 0..3 white square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230949 extends DiagonalColorings {

  /** Construct the sequence. */
  public A230949() {
    super(4, 3, Side.WHITE, Rule.CYCLIC);
  }
}
