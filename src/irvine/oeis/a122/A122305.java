package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122305 Row 4 of A122283.
 * @author Gregory Morse
 */
public class A122305 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122305() {
    super(4, Traversal.DEEPEN);
  }
}
