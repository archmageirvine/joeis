package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222719 Number of nX3 0..3 arrays with exactly floor(nX3/2) elements equal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222719 extends ArraySelector {

  /** Construct the sequence. */
  public A222719() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL_ANTIDIAGONAL, true, true), 1, n -> new int[] {n, 3});
  }
}
