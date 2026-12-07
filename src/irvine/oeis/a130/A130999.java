package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130999 Signature permutation of a Catalan automorphism: row 15 of A122288.
 * @author Gregory Morse
 */
public class A130999 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130999() {
    super(15, Traversal.KROF_SPINE);
  }
}
