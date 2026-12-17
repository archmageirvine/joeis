package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230189 Number of 6Xn 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230189 extends NeighborColorings {

  /** Construct the sequence. */
  public A230189() {
    super(6, 3, false, true, true, false);
  }
}
