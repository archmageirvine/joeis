package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222497 Number of n X 5 0..3 arrays with exactly floor(n*5/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222497 extends ArraySelector {

  /** Construct the sequence. */
  public A222497() {
    super(1, new ColorOrbitNeighborArray(4, Directions.DIAGONAL_ANTIDIAGONAL, false, true), 1, n -> new int[] {n, 5});
  }
}
