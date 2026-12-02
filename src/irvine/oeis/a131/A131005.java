package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131005 Signature permutation of a Catalan automorphism: row 19 of A122288.
 * @author Gregory Morse
 */
public class A131005 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131005() {
    super(19, Traversal.KROF_SPINE);
  }
}
