package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230336 Number of nX7 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230336 extends NeighborColorings {

  /** Construct the sequence. */
  public A230336() {
    super(7, 3, true, true, true, true);
  }
}
