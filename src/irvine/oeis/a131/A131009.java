package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131009 Signature permutation of a Catalan automorphism: row 12 of A122288.
 * @author Gregory Morse
 */
public class A131009 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131009() {
    super(12, Traversal.KROF_SPINE);
  }
}
