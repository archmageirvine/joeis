package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283279 Number of nX5 0..1 arrays with no 1 equal to more than two of its horizontal, vertical and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283279 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283279() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
