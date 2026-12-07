package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131157 Signature permutation of a Catalan automorphism: row 14 of A122285.
 * @author Gregory Morse
 */
public class A131157 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131157() {
    super(14, Traversal.ENIPS_SPINE);
  }
}
