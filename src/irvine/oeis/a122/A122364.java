package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122364 Row 2 of A122290.
 * @author Gregory Morse
 */
public class A122364 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122364() {
    super(2, Traversal.KROF_KROF);
  }
}
