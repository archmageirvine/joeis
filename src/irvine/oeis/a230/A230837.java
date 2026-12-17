package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230837 Number of n X 4 0..3 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230837 extends NeighborColorings {

  /** Construct the sequence. */
  public A230837() {
    super(4, 4, true, true, true, true);
  }
}
