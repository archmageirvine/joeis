package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230732 Number of 4 X n 0..5 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230732 extends NeighborColorings {

  /** Construct the sequence. */
  public A230732() {
    super(4, 6, false, true, true, true);
  }
}
