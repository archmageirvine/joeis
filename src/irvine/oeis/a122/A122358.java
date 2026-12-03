package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122358 Row 13 of A122202.
 * @author Gregory Morse
 */
public class A122358 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122358() {
    super(13, Traversal.KROF);
  }
}
