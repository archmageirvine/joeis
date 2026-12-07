package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122335 Row 19 of A122283.
 * @author Gregory Morse
 */
public class A122335 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122335() {
    super(19, Traversal.DEEPEN);
  }
}
