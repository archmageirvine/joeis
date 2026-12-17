package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230188 Number of 5Xn 0..2 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230188 extends NeighborColorings {

  /** Construct the sequence. */
  public A230188() {
    super(5, 3, false, true, true, false);
  }
}
