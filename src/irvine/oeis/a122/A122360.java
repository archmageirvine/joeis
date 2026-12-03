package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122360 Row 14 of A122202.
 * @author Gregory Morse
 */
public class A122360 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122360() {
    super(14, Traversal.KROF);
  }
}
