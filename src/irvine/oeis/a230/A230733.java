package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230733 Number of 5Xn 0..5 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 6, and upper left element zero.
 * @author Gregory Morse
 */
public class A230733 extends NeighborColorings {

  /** Construct the sequence. */
  public A230733() {
    super(5, 6, false, true, true, true);
  }
}
