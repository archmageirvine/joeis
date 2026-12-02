package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130987 Signature permutation of a Catalan automorphism: row 8 of A122288.
 * @author Gregory Morse
 */
public class A130987 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130987() {
    super(8, Traversal.KROF_SPINE);
  }
}
