package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122323 Row 13 of A122283.
 * @author Gregory Morse
 */
public class A122323 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122323() {
    super(13, Traversal.DEEPEN);
  }
}
