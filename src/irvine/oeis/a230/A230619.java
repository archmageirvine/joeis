package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230619 Number of 7Xn 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230619 extends NeighborColorings {

  /** Construct the sequence. */
  public A230619() {
    super(7, 3, false, true, true, true);
  }
}
