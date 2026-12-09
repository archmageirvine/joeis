package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222577 Number of 5Xn 0..2 arrays with no more than floor(5Xn/2) elements unequal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222577 extends ArraySelector {

  /** Construct the sequence. */
  public A222577() {
    super(1, new ColorOrbitNeighborArray(3, Directions.DIAGONAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {5, n});
  }
}
