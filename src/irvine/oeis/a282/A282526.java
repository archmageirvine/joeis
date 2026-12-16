package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282526 Number of nX6 0..1 arrays with no 1 equal to more than two of its king-move neighbors.
 * @author Gregory Morse
 */
public class A282526 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282526() {
    super(6, Directions.KING, 0, 1, 2);
  }
}
