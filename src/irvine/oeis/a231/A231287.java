package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorings;

/**
 * A231287 Number of 4Xn 0..3 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231287 extends NeighborColorings {

  /** Construct the sequence. */
  public A231287() {
    super(4, 4, false, true, true, true);
  }
}
