package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283697 Number of 7Xn 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A283697 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283697() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2);
  }
}
