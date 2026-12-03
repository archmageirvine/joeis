package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122356 Row 20 of A122202.
 * @author Gregory Morse
 */
public class A122356 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122356() {
    super(20, Traversal.KROF);
  }
}
