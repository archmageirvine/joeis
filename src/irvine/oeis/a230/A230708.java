package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;

/**
 * A230708 T(n,k)=Number of (n+3)X(k+3) 0..2 white square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230708 extends DiagonalColorings {

  /** Construct the sequence. */
  public A230708() {
    super(3, 3, Side.WHITE, Rule.CYCLIC);
  }
}
