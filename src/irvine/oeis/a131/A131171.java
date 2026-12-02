package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131171 Signature permutation of a Catalan automorphism: row 12 of A122285.
 * @author Gregory Morse
 */
public class A131171 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131171() {
    super(12, Traversal.ENIPS_SPINE);
  }
}
