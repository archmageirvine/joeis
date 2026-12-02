package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131001 Signature permutation of a Catalan automorphism: row 16 of A122288.
 * @author Gregory Morse
 */
public class A131001 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131001() {
    super(16, Traversal.KROF_SPINE);
  }
}
