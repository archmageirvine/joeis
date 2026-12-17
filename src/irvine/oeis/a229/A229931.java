package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorings;

/**
 * A229931 Number of nX5 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229931 extends NeighborColorings {

  /** Construct the sequence. */
  public A229931() {
    super(5, 3, true, true, true, false);
  }
}
