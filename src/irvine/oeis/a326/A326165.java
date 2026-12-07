package irvine.oeis.a326;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A326165 T(n,k) = Number of n X k 0..1 arrays with every element unequal to 0, 1, 3, 4 or 5 horizontally, vertically or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A326165 extends KingNeighborTable {

  /** Construct the sequence. */
  public A326165() {
    super(Directions.VERTICAL_ANTIDIAGONAL, false, 0, 1, 3, 4, 5);
  }
}
