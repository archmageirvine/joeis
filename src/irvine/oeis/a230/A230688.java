package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230688 Number of 4Xn 0..6 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 7, and upper left element zero.
 * @author Gregory Morse
 */
public class A230688 extends NeighborColorings {

  /** Construct the sequence. */
  public A230688() {
    super(4, 7, false, true, true, true);
  }
}
