package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122293 Row 11 of A122201.
 * @author Gregory Morse
 */
public class A122293 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122293() {
    super(11, Traversal.FORK);
  }
}
