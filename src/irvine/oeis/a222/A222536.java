package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222536 Number of nX3 0..1 arrays with no more than floor(nX3/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222536 extends ArraySelector {

  /** Construct the sequence. */
  public A222536() {
    super(1, new ColorOrbitNeighborArray(2, Directions.DIAGONAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {n, 3});
  }
}
