package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281719 Number of 5Xn 0..1 arrays with no element unequal to a strict majority of its horizontal, diagonal and antidiagonal neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281719 extends ArraySelector {

  /** Construct the sequence. */
  public A281719() {
    super(1, new ColorOrbitNeighborArray(2, Directions.DIAGONAL_ANTIDIAGONAL, false, 0), 1, n -> new int[] {5, n});
  }
}
