package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A231419
 * @author Gregory Morse
 */
public class A231419 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A231419() {
    super(1, 2, 3, Directions.DIAGONAL_ANTIDIAGONAL, true, 0);
  }
}
