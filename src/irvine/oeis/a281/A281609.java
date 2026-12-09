package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281609 Number of 6Xn 0..2 arrays with no element equal to more than one of its horizontal, diagonal or antidiagonal neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281609 extends ArraySelector {

  /** Construct the sequence. */
  public A281609() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1), 1, n -> new int[] {6, n});
  }
}
