package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A231419 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with no element equal to a strict majority of its horizontal, diagonal and antidiagonal neighbors, with values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A231419 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A231419() {
    super(1, 2, 3, Directions.DIAGONAL_ANTIDIAGONAL, true, 0);
  }
}
