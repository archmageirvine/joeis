package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorings;

/**
 * A230838 Number of nX5 0..3 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230838 extends NeighborColorings {

  /** Construct the sequence. */
  public A230838() {
    super(5, 4, true, true, true, true);
  }
}
