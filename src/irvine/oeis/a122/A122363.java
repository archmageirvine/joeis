package irvine.oeis.a122;

import irvine.oeis.CatalanTreePermutation;

/**
 * A122363 Row 2 of A122289.
 * @author Gregory Morse
 */
public class A122363 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A122363() {
    super(2, Traversal.FORK_FORK);
  }
}
