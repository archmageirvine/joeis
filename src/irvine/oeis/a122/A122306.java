package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122306 Row 6 of A122284.
 * @author Gregory Morse
 */
public class A122306 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122306() {
    super(6, Traversal.NEPEED);
  }
}
