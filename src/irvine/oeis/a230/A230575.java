package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230575 Number of 6Xn 0..4 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230575 extends NeighborColorings {

  /** Construct the sequence. */
  public A230575() {
    super(6, 5, false, true, true, true);
  }
}
