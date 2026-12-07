package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131161 Signature permutation of a Catalan automorphism: row 16 of A122285.
 * @author Gregory Morse
 */
public class A131161 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131161() {
    super(16, Traversal.ENIPS_SPINE);
  }
}
