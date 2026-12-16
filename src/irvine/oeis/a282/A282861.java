package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282861 Number of nX7 0..1 arrays with no 1 equal to more than one of its horizontal, vertical and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A282861 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282861() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 1);
  }
}
