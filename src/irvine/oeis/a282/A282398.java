package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282398 Number of nX7 0..1 arrays with no 1 equal to more than three of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282398 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282398() {
    super(7, Directions.KING, 0, 1, 2, 3);
  }
}
