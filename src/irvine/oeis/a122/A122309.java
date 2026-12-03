package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122309 Row 6 of A122283.
 * @author Gregory Morse
 */
public class A122309 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122309() {
    super(6, Traversal.DEEPEN);
  }
}
