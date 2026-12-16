package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283280 Number of nX6 0..1 arrays with no 1 equal to more than two of its horizontal, vertical and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283280 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283280() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
