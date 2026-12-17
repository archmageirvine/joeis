package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorings;

/**
 * A231284 Number of nX7 0..3 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231284 extends NeighborColorings {

  /** Construct the sequence. */
  public A231284() {
    super(7, 4, true, false, true, true);
  }
}
