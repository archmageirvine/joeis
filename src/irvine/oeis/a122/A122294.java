package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122294 Row 9 of A122202.
 * @author Gregory Morse
 */
public class A122294 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122294() {
    super(9, Traversal.KROF);
  }
}
