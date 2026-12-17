package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230531 Number of nX4 0..6 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 7, and upper left element zero.
 * @author Gregory Morse
 */
public class A230531 extends NeighborColorings {

  /** Construct the sequence. */
  public A230531() {
    super(4, 7, true, true, false, true);
  }
}
