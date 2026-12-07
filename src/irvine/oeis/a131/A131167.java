package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131167 Signature permutation of a Catalan automorphism: row 20 of A122285.
 * @author Gregory Morse
 */
public class A131167 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131167() {
    super(20, Traversal.ENIPS_SPINE);
  }
}
