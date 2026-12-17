package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230573 Number of 4 X n 0..4 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230573 extends NeighborColorings {

  /** Construct the sequence. */
  public A230573() {
    super(4, 5, false, true, true, true);
  }
}
