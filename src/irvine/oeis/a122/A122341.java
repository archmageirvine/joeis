package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122341 Row 3 of A122201.
 * @author Gregory Morse
 */
public class A122341 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122341() {
    super(3, Traversal.FORK);
  }
}
