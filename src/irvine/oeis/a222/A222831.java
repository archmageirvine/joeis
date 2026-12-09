package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222831 Number of nX4 0..3 arrays with exactly floor(nX4/2) elements equal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222831 extends ArraySelector {

  /** Construct the sequence. */
  public A222831() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL, true, true), 1, n -> new int[] {n, 4});
  }
}
