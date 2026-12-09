package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222505 Number of nX4 0..1 arrays with exactly floor(nX4/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222505 extends ArraySelector {

  /** Construct the sequence. */
  public A222505() {
    super(1, new ColorOrbitNeighborArray(2, Directions.DIAGONAL_ANTIDIAGONAL, false, true), 1, n -> new int[] {n, 4});
  }
}
