package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283689 Number of nX6 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283689 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283689() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
