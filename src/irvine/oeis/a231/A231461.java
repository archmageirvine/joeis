package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231461 Number of (n+1)X(5+1) 0..3 arrays with no element unequal to a strict majority of its horizontal, diagonal and antidiagonal neighbors, with values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A231461 extends ArraySelector {

  /** Construct the sequence. */
  public A231461() {
    super(1, new ColorOrbitNeighborArray(4, Directions.DIAGONAL_ANTIDIAGONAL, false, 0), 1, n -> new int[] {n + 1, 6});
  }
}
