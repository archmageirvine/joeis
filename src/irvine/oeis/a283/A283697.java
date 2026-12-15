package irvine.oeis.a283;

import irvine.oeis.KingNeighborArray;

/**
 * A283697
 * @author Gregory Morse
 */
public class A283697 extends KingNeighborArray {

  /** Construct the sequence. */
  public A283697() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, 0, 1, 2);
  }
}
