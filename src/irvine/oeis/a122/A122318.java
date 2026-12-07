package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122318 Row 10 of A122284.
 * @author Gregory Morse
 */
public class A122318 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122318() {
    super(10, Traversal.NEPEED);
  }
}
