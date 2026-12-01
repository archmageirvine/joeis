package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305690 Number of nX6 0..1 arrays with every element unequal to 1, 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305690 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305690() {
    super(6, false, 1, 2, 3, 4, 5, 6);
  }
}
