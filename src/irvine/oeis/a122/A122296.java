package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122296 Row 18 of A122202.
 * @author Gregory Morse
 */
public class A122296 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122296() {
    super(18, Traversal.KROF);
  }
}
