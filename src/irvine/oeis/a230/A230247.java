package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230247 Number of nX4 0..3 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230247 extends NeighborColorings {

  /** Construct the sequence. */
  public A230247() {
    super(4, 4, true, true, false, true);
  }
}
