package irvine.oeis.a390;

import irvine.oeis.base.BinaryIndexAdjacent;

/**
 * A390090 Irregular triangle read by rows where row n lists the first differences of the binary indices of n.
 * @author Gregory Morse
 */
public class A390090 extends BinaryIndexAdjacent {

  /** Construct the sequence. */
  public A390090() {
    super(3, false);
  }
}
