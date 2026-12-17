package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230917 Number of 4Xn 0..7 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 8, and upper left element zero.
 * @author Gregory Morse
 */
public class A230917 extends NeighborColorings {

  /** Construct the sequence. */
  public A230917() {
    super(4, 8, false, true, true, true);
  }
}
