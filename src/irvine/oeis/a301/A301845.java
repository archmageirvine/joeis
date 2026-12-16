package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray;

/**
 * A301845 Number of 5Xn 0..1 arrays with every element equal to 0, 1 or 2 horizontally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301845 extends KingNeighborArray {

  /** Construct the sequence. */
  public A301845() {
    super(5, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true, 0, 1, 2);
  }
}
