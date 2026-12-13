package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279703
 * @author Gregory Morse
 */
public class A279703 extends ArraySelector {

  /** Construct the sequence. */
  public A279703() {
    super(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0), 1, n -> new int[] {n, n});
  }
}
