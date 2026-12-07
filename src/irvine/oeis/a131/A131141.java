package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131141 Signature permutation of a Catalan automorphism: row 3 of A122285.
 * @author Gregory Morse
 */
public class A131141 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131141() {
    super(3, Traversal.ENIPS_SPINE);
  }
}
