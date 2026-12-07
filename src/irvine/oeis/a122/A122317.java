package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122317 Row 10 of A122283.
 * @author Gregory Morse
 */
public class A122317 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122317() {
    super(10, Traversal.DEEPEN);
  }
}
