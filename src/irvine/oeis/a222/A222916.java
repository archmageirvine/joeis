package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222916 Number of nX5 0..2 arrays with exactly floor(nX5/2) elements equal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222916 extends ArraySelector {

  /** Construct the sequence. */
  public A222916() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL_ANTIDIAGONAL, true, true), 1, n -> new int[] {n, 5});
  }
}
