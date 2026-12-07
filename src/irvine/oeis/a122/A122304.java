package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122304 Row 3 of A122284.
 * @author Gregory Morse
 */
public class A122304 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122304() {
    super(3, Traversal.NEPEED);
  }
}
