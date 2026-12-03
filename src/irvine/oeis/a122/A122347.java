package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122347 Row 6 of A122201.
 * @author Gregory Morse
 */
public class A122347 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122347() {
    super(6, Traversal.FORK);
  }
}
