package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230590 Number of nX4 0..5 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230590 extends NeighborColorings {

  /** Construct the sequence. */
  public A230590() {
    super(4, 6, true, true, false, true);
  }
}
