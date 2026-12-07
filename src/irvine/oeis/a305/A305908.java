package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305908 Number of nX5 0..1 arrays with every element unequal to 0, 1, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305908 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305908() {
    super(5, false, 0, 1, 2, 4, 5, 7);
  }
}
