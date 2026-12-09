package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222547 Number of 7Xn 0..1 arrays with no more than floor(7Xn/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222547 extends ArraySelector {

  /** Construct the sequence. */
  public A222547() {
    super(1, new ColorOrbitNeighborArray(2, Directions.DIAGONAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {7, n});
  }
}
