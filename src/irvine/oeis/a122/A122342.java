package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122342 Row 3 of A122202.
 * @author Gregory Morse
 */
public class A122342 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122342() {
    super(3, Traversal.KROF);
  }
}
