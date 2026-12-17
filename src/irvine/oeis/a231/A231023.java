package irvine.oeis.a231;

import irvine.oeis.array.DiagonalColorings;

/**
 * A231023 T(n,k)=Number of (n+3)X(k+3) 0..3 black square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231023 extends DiagonalColorings {

  /** Construct the sequence. */
  public A231023() {
    super(4, 3, Side.BLACK, Rule.CYCLIC);
  }
}
