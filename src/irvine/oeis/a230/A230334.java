package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230334 Number of nX5 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230334 extends NeighborColorings {

  /** Construct the sequence. */
  public A230334() {
    super(5, 3, true, true, true, true);
  }
}
