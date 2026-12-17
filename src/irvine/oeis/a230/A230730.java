package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;

/**
 * A230730 T(n,k)=Number of nXk 0..5 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230730 extends SlantedNeighborArrays {

  /** Construct the sequence. */
  public A230730() {
    super(6, true, false);
  }
}
