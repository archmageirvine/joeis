package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283690 Number of nX7 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283690 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283690() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
