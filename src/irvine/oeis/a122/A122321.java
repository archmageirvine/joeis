package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122321 Row 12 of A122283.
 * @author Gregory Morse
 */
public class A122321 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122321() {
    super(12, Traversal.DEEPEN);
  }
}
