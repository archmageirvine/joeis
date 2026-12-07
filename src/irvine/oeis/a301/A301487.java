package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301487 Number of nX4 0..1 arrays with every element equal to 0, 1, 2, 4, 5 or 6 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301487 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301487() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1, 2, 4, 5, 6);
  }
}
