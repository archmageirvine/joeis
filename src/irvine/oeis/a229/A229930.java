package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorings;

/**
 * A229930 Number of nX4 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229930 extends NeighborColorings {

  /** Construct the sequence. */
  public A229930() {
    super(4, 3, true, true, true, false);
  }
}
