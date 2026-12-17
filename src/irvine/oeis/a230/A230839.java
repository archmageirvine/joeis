package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230839 Number of nX6 0..3 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230839 extends NeighborColorings {

  /** Construct the sequence. */
  public A230839() {
    super(6, 4, true, true, true, true);
  }
}
