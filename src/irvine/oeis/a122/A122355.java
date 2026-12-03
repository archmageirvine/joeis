package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122355 Row 16 of A122201.
 * @author Gregory Morse
 */
public class A122355 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122355() {
    super(16, Traversal.FORK);
  }
}
