package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279970
 * @author Gregory Morse
 */
public class A279970 extends ArraySelector {

  /** Construct the sequence. */
  public A279970() {
    super(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, true, 2), 1, n -> new int[] {n, n});
  }
}
