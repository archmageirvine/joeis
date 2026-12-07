package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131007 Signature permutation of a Catalan automorphism: row 20 of A122288.
 * @author Gregory Morse
 */
public class A131007 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131007() {
    super(20, Traversal.KROF_SPINE);
  }
}
