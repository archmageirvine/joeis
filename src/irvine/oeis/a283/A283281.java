package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283281 Number of nX7 0..1 arrays with no 1 equal to more than two of its horizontal, vertical and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283281 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283281() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 2);
  }
}
