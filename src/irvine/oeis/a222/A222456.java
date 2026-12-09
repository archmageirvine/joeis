package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A222456 T(n,k) = Number of n X k 0..1 arrays with exactly floor(n X k/2) elements unequal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222456 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A222456() {
    super(2, Directions.VERTICAL_ANTIDIAGONAL, false, true);
  }
}
