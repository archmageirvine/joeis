package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122340 Row 15 of A122284.
 * @author Gregory Morse
 */
public class A122340 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122340() {
    super(15, Traversal.NEPEED);
  }
}
