package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122348 Row 4 of A122202.
 * @author Gregory Morse
 */
public class A122348 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122348() {
    super(4, Traversal.KROF);
  }
}
