package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122319 Row 11 of A122283.
 * @author Gregory Morse
 */
public class A122319 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122319() {
    super(11, Traversal.DEEPEN);
  }
}
