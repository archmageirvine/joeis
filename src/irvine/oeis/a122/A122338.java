package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122338 Row 16 of A122284.
 * @author Gregory Morse
 */
public class A122338 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122338() {
    super(16, Traversal.NEPEED);
  }
}
