package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122331 Row 17 of A122283.
 * @author Gregory Morse
 */
public class A122331 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122331() {
    super(17, Traversal.DEEPEN);
  }
}
