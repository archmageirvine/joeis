package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230617 Number of 5Xn 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230617 extends NeighborColorings {

  /** Construct the sequence. */
  public A230617() {
    super(5, 3, false, true, true, true);
  }
}
