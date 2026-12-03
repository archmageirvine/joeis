package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122361 Row 20 of A122201.
 * @author Gregory Morse
 */
public class A122361 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122361() {
    super(20, Traversal.FORK);
  }
}
