package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230274 Number of n X 7 0..2 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230274 extends NeighborColorings {

  /** Construct the sequence. */
  public A230274() {
    super(7, 3, true, true, false, true);
  }
}
