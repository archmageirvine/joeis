package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230397 Number of nX6 0..4 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 5, and upper left element zero.
 * @author Gregory Morse
 */
public class A230397 extends NeighborColorings {

  /** Construct the sequence. */
  public A230397() {
    super(6, 5, true, true, false, true);
  }
}
