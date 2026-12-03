package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122353 Row 15 of A122201.
 * @author Gregory Morse
 */
public class A122353 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122353() {
    super(15, Traversal.FORK);
  }
}
