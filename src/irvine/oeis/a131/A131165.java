package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131165 Signature permutation of a Catalan automorphism: row 19 of A122285.
 * @author Gregory Morse
 */
public class A131165 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131165() {
    super(19, Traversal.ENIPS_SPINE);
  }
}
