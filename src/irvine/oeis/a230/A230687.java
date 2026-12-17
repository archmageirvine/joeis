package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230687 Number of 3Xn 0..6 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 7, and upper left element zero.
 * @author Gregory Morse
 */
public class A230687 extends NeighborColorings {

  /** Construct the sequence. */
  public A230687() {
    super(3, 7, false, true, true, true);
  }
}
