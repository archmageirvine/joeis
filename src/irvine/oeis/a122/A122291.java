package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122291 Row 10 of A122201.
 * @author Gregory Morse
 */
public class A122291 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122291() {
    super(10, Traversal.FORK);
  }
}
