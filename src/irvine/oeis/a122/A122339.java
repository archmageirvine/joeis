package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122339 Row 21 of A122283.
 * @author Gregory Morse
 */
public class A122339 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122339() {
    super(21, Traversal.DEEPEN);
  }
}
