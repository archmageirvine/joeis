package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;

/**
 * A230614 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230614 extends SlantedNeighborArrays {

  /** Construct the sequence. */
  public A230614() {
    super(3, true, false);
  }
}
