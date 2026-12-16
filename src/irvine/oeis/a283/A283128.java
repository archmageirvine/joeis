package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283128 Number of nX6 0..1 arrays with no 1 equal to more than two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A283128 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283128() {
    super(6, Directions.VERTICAL, 0, 1, 2);
  }
}
