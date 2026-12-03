package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122295 Row 13 of A122201.
 * @author Gregory Morse
 */
public class A122295 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122295() {
    super(13, Traversal.FORK);
  }
}
