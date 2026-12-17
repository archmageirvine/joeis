package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorings;

/**
 * A231288 Number of 5Xn 0..3 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231288 extends NeighborColorings {

  /** Construct the sequence. */
  public A231288() {
    super(5, 4, false, true, true, true);
  }
}
