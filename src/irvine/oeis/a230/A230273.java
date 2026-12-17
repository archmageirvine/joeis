package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230273 Number of nX6 0..2 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230273 extends NeighborColorings {

  /** Construct the sequence. */
  public A230273() {
    super(6, 3, true, true, false, true);
  }
}
