package irvine.oeis.a282;

import irvine.oeis.KingNeighborArray;

/**
 * A282314
 * @author Gregory Morse
 */
public class A282314 extends KingNeighborArray {

  /** Construct the sequence. */
  public A282314() {
    super(6, Directions.KING, 0, 1, 2, 3, 4);
  }
}
