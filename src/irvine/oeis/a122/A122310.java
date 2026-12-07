package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122310 Row 4 of A122284.
 * @author Gregory Morse
 */
public class A122310 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122310() {
    super(4, Traversal.NEPEED);
  }
}
