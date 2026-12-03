package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122298 Row 19 of A122202.
 * @author Gregory Morse
 */
public class A122298 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122298() {
    super(19, Traversal.KROF);
  }
}
