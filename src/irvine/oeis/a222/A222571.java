package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222571 Number of nX6 0..2 arrays with no more than floor(nX6/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222571 extends ArraySelector {

  /** Construct the sequence. */
  public A222571() {
    super(1, new ColorOrbitNeighborArray(3, Directions.DIAGONAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {n, 6});
  }
}
