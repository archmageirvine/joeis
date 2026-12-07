package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131003 Signature permutation of a Catalan automorphism: row 18 of A122288.
 * @author Gregory Morse
 */
public class A131003 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131003() {
    super(18, Traversal.KROF_SPINE);
  }
}
