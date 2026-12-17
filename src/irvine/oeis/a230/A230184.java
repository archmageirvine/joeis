package irvine.oeis.a230;

import irvine.oeis.array.SlantedNeighborArrays;

/**
 * A230184 T(n,k)=Number of nXk 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230184 extends SlantedNeighborArrays {

  /** Construct the sequence. */
  public A230184() {
    super(3, false, false);
  }
}
