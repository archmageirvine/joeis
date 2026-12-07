package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131143 Signature permutation of a Catalan automorphism: row 4 of A122285.
 * @author Gregory Morse
 */
public class A131143 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131143() {
    super(4, Traversal.ENIPS_SPINE);
  }
}
