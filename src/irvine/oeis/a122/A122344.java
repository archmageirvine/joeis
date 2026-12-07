package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122344 Row 6 of A122202.
 * @author Gregory Morse
 */
public class A122344 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122344() {
    super(6, Traversal.KROF);
  }
}
