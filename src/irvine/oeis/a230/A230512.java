package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230512 Number of nX5 0..7 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 8, and upper left element zero.
 * @author Gregory Morse
 */
public class A230512 extends NeighborColorings {

  /** Construct the sequence. */
  public A230512() {
    super(5, 8, true, true, false, true);
  }
}
