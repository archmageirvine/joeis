package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230591 Number of nX5 0..5 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230591 extends NeighborColorings {

  /** Construct the sequence. */
  public A230591() {
    super(5, 6, true, true, false, true);
  }
}
