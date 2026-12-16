package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283414 Number of n X 7 0..1 arrays with no 1 equal to more than three of its horizontal, vertical and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283414 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283414() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2, 3);
  }
}
