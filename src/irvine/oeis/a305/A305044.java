package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray;

/**
 * A305044 Number of nX5 0..1 arrays with every element unequal to 0, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305044 extends KingNeighborArray {

  /** Construct the sequence. */
  public A305044() {
    super(5, false, 0, 2, 3, 6, 7);
  }
}
