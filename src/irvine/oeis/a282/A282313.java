package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282313 Number of nX5 0..1 arrays with no 1 equal to more than four of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282313 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282313() {
    super(5, Directions.KING, 0, 1, 2, 3, 4);
  }
}
