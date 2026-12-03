package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122320 Row 9 of A122284.
 * @author Gregory Morse
 */
public class A122320 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122320() {
    super(9, Traversal.NEPEED);
  }
}
