package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122311 Row 7 of A122283.
 * @author Gregory Morse
 */
public class A122311 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122311() {
    super(7, Traversal.DEEPEN);
  }
}
