package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279734
 * @author Gregory Morse
 */
public class A279734 extends ArraySelector {

  /** Construct the sequence. */
  public A279734() {
    super(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, true, 1), 1, n -> new int[] {n, n});
  }
}
