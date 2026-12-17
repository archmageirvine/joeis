package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorings;

/**
 * A229932 Number of nX6 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229932 extends NeighborColorings {

  /** Construct the sequence. */
  public A229932() {
    super(6, 3, true, true, true, false);
  }
}
