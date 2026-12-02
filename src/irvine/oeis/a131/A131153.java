package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131153 Signature permutation of a Catalan automorphism: row 11 of A122285.
 * @author Gregory Morse
 */
public class A131153 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131153() {
    super(11, Traversal.ENIPS_SPINE);
  }
}
