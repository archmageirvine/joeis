package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A231324
 * @author Gregory Morse
 */
public class A231324 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A231324() {
    super(1, 2, 3, Directions.BOTH_DIAGONALS, true, 0);
  }
}
