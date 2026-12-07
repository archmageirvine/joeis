package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122328 Row 21 of A122284.
 * @author Gregory Morse
 */
public class A122328 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122328() {
    super(21, Traversal.NEPEED);
  }
}
