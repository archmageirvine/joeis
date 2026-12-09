package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222503 Number of 4Xn 0..3 arrays with exactly floor(4Xn/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222503 extends ArraySelector {

  /** Construct the sequence. */
  public A222503() {
    super(1, new ColorOrbitNeighborArray(4, Directions.DIAGONAL_ANTIDIAGONAL, false, true), 1, n -> new int[] {4, n});
  }
}
