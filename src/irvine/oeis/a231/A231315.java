package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A231315
 * @author Gregory Morse
 */
public class A231315 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A231315() {
    super(1, 2, 3, Directions.KING, true, 0);
  }
}
