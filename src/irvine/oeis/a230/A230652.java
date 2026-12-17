package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;

/**
 * A230652 T(n,k)=Number of nXk 0..2 white square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230652 extends DiagonalColorings {

  /** Construct the sequence. */
  public A230652() {
    super(3, 0, Side.WHITE, Rule.COMPLEMENT);
  }
}
