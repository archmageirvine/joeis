package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222568 Number of nX3 0..2 arrays with no more than floor(nX3/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222568 extends ArraySelector {

  /** Construct the sequence. */
  public A222568() {
    super(1, new ColorOrbitNeighborArray(3, Directions.DIAGONAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {n, 3});
  }
}
