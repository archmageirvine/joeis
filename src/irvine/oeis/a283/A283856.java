package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283856 Number of n X 7 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283856 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283856() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1, 2, 3);
  }
}
