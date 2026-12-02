package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130993 Signature permutation of a Catalan automorphism: row 11 of A122288.
 * @author Gregory Morse
 */
public class A130993 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130993() {
    super(11, Traversal.KROF_SPINE);
  }
}
