package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122346 Row 5 of A122202.
 * @author Gregory Morse
 */
public class A122346 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122346() {
    super(5, Traversal.KROF);
  }
}
