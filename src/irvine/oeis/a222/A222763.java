package irvine.oeis.a222;

import irvine.math.z.Z;
import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222763 Number of n X 2 0..1 arrays with exactly floor(nX2/2) elements unequal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A222763 extends PrependSequence {

  /** Construct the sequence. */
  public A222763() {
    super(new ArraySelector(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, false, true), 1, n -> new int[] {n, 2}), Z.ONE);
  }
}
