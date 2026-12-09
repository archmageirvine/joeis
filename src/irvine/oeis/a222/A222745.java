package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222745 Number of nX6 0..3 arrays with exactly floor(nX6/2) elements equal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222745 extends ArraySelector {

  /** Construct the sequence. */
  public A222745() {
    super(1, new ColorOrbitNeighborArray(4, Directions.HORIZONTAL_ANTIDIAGONAL, true, true), 1, n -> new int[] {n, 6});
  }
}
