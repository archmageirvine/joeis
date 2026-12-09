package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222718 Number of nX2 0..3 arrays with exactly floor(nX2/2) elements equal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222718 extends ArraySelector {

  /** Construct the sequence. */
  public A222718() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL_ANTIDIAGONAL, true, true), 1, n -> new int[] {n, 2});
  }
}
