package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283129 Number of nX7 0..1 arrays with no 1 equal to more than two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A283129 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283129() {
    super(7, Directions.VERTICAL, 0, 1, 2);
  }
}
