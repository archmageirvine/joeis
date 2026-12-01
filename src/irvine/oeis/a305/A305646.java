package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305646 Number of nX5 0..1 arrays with every element unequal to 0, 1, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305646 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305646() {
    super(5, false, 0, 1, 3, 4, 5, 6);
  }
}
