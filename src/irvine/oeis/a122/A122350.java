package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122350 Row 7 of A122202.
 * @author Gregory Morse
 */
public class A122350 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122350() {
    super(7, Traversal.KROF);
  }
}
