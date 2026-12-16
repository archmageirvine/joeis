package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282860 Number of n X 6 0..1 arrays with no 1 equal to more than one of its horizontal, vertical and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A282860 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282860() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 1);
  }
}
