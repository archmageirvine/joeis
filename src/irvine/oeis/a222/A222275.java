package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222275 T(n,k) = Number of n X k 0..3 arrays with exactly floor(n X k/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222275 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222275() {
    super(4, Directions.VERTICAL, false, true);
  }
}
