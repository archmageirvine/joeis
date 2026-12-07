package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122303 Row 3 of A122283.
 * @author Gregory Morse
 */
public class A122303 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122303() {
    super(3, Traversal.DEEPEN);
  }
}
