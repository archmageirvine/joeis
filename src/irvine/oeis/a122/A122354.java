package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122354 Row 21 of A122202.
 * @author Gregory Morse
 */
public class A122354 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122354() {
    super(21, Traversal.KROF);
  }
}
