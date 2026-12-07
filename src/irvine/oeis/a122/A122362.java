package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122362 Row 16 of A122202.
 * @author Gregory Morse
 */
public class A122362 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122362() {
    super(16, Traversal.KROF);
  }
}
