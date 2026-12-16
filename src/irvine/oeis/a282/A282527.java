package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282527 Number of n X 7 0..1 arrays with no 1 equal to more than two of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282527 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282527() {
    super(7, Directions.KING, 0, 1, 2);
  }
}
