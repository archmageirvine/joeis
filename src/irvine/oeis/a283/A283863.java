package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283863 Number of 7Xn 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283863 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283863() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2, 3);
  }
}
