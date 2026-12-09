package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222875 Number of nX5 0..3 arrays with no more than floor(nX5/2) elements equal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222875 extends ArraySelector {

  /** Construct the sequence. */
  public A222875() {
    super(1, new ColorOrbitNeighborArray(4, Directions.HORIZONTAL_ANTIDIAGONAL, true, false), 1, n -> new int[] {n, 5});
  }
}
