package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122292 Row 10 of A122202.
 * @author Gregory Morse
 */
public class A122292 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122292() {
    super(10, Traversal.KROF);
  }
}
