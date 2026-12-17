package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;

/**
 * A230915 T(n,k)=Number of nXk 0..7 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 8, and upper left element zero.
 * @author Gregory Morse
 */
public class A230915 extends SlantedNeighborArrays {

  /** Construct the sequence. */
  public A230915() {
    super(8, true, false);
  }
}
