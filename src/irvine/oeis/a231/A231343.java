package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A231343
 * @author Gregory Morse
 */
public class A231343 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A231343() {
    super(1, 2, 4, Directions.VERTICAL, false, 0);
  }
}
