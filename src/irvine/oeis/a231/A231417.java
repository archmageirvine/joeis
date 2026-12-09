package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231417 Number of (n+1)X(5+1) 0..2 arrays with no element equal to a strict majority of its horizontal, diagonal and antidiagonal neighbors, with values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A231417 extends ArraySelector {

  /** Construct the sequence. */
  public A231417() {
    super(1, new ColorOrbitNeighborArray(3, Directions.DIAGONAL_ANTIDIAGONAL, true, 0), 1, n -> new int[] {n + 1, 6});
  }
}
