package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122325 Row 14 of A122283.
 * @author Gregory Morse
 */
public class A122325 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122325() {
    super(14, Traversal.DEEPEN);
  }
}
