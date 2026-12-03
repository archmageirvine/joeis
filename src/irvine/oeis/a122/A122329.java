package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122329 Row 16 of A122283.
 * @author Gregory Morse
 */
public class A122329 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122329() {
    super(16, Traversal.DEEPEN);
  }
}
