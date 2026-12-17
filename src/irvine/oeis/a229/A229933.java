package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorings;

/**
 * A229933 Number of nX7 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229933 extends NeighborColorings {

  /** Construct the sequence. */
  public A229933() {
    super(7, 3, true, true, true, false);
  }
}
