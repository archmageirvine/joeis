package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231225 Number of (n+2)X(6+2) 0..2 arrays with no element unequal to a strict majority of its horizontal, vertical, diagonal and antidiagonal neighbors, with values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A231225 extends ArraySelector {

  /** Construct the sequence. */
  public A231225() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, 0), 1, n -> new int[] {n + 2, 8});
  }
}
