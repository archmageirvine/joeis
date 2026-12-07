package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122330 Row 20 of A122284.
 * @author Gregory Morse
 */
public class A122330 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122330() {
    super(20, Traversal.NEPEED);
  }
}
