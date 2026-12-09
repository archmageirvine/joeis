package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223144 Number of nX2 0..2 arrays with no more than floor(nX2/2) elements equal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223144 extends ArraySelector {

  /** Construct the sequence. */
  public A223144() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL_ANTIDIAGONAL, true, false), 1, n -> new int[] {n, 2});
  }
}
