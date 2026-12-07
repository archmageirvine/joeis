package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122307 Row 5 of A122283.
 * @author Gregory Morse
 */
public class A122307 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122307() {
    super(5, Traversal.DEEPEN);
  }
}
