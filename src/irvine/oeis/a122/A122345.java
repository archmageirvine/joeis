package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122345 Row 5 of A122201.
 * @author Gregory Morse
 */
public class A122345 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122345() {
    super(5, Traversal.FORK);
  }
}
