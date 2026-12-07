package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122343 Row 4 of A122201.
 * @author Gregory Morse
 */
public class A122343 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122343() {
    super(4, Traversal.FORK);
  }
}
