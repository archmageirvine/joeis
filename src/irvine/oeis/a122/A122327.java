package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122327 Row 15 of A122283.
 * @author Gregory Morse
 */
public class A122327 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122327() {
    super(15, Traversal.DEEPEN);
  }
}
