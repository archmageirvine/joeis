package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122315 Row 9 of A122283.
 * @author Gregory Morse
 */
public class A122315 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122315() {
    super(9, Traversal.DEEPEN);
  }
}
