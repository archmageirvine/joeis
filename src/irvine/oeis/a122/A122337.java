package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122337 Row 20 of A122283.
 * @author Gregory Morse
 */
public class A122337 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122337() {
    super(20, Traversal.DEEPEN);
  }
}
