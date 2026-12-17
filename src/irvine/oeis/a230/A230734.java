package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230734 Number of 6Xn 0..5 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230734 extends NeighborColorings {

  /** Construct the sequence. */
  public A230734() {
    super(6, 6, false, true, true, true);
  }
}
