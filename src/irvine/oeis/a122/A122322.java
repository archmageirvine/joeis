package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122322 Row 17 of A122284.
 * @author Gregory Morse
 */
public class A122322 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122322() {
    super(17, Traversal.NEPEED);
  }
}
