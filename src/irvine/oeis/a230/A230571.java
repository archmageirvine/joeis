package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;

/**
 * A230571 T(n,k)=Number of nXk 0..4 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230571 extends SlantedNeighborArrays {

  /** Construct the sequence. */
  public A230571() {
    super(5, true, false);
  }
}
