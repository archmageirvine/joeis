package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A221037
 * @author Gregory Morse
 */
public class A221037 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A221037() {
    super(3, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, -1);
  }
}
