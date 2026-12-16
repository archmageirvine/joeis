package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283862 Number of 6Xn 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283862 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283862() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2, 3);
  }
}
