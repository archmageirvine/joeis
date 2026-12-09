package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222629 Number of nX2 0..1 arrays with no more than floor(nX2/2) elements unequal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222629 extends ArraySelector {

  /** Construct the sequence. */
  public A222629() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {n, 2});
  }
}
