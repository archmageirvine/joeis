package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131159 Signature permutation of a Catalan automorphism: row 15 of A122285.
 * @author Gregory Morse
 */
public class A131159 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131159() {
    super(15, Traversal.ENIPS_SPINE);
  }
}
