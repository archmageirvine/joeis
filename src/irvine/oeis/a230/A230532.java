package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230532 Number of nX5 0..6 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 7, and upper left element zero.
 * @author Gregory Morse
 */
public class A230532 extends NeighborColorings {

  /** Construct the sequence. */
  public A230532() {
    super(5, 7, true, true, false, true);
  }
}
