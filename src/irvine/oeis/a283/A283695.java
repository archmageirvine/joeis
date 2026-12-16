package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283695 Number of 5Xn 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283695 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283695() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2);
  }
}
