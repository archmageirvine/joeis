package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A280217 T(n,k) = Number of n X k 0..2 arrays with no element unequal to a strict majority of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280217 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A280217() {
    super(1, 1, 3, Directions.VERTICAL_ANTIDIAGONAL, false, 2);
  }
}
