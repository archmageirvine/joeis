package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131163 Signature permutation of a Catalan automorphism: row 18 of A122285.
 * @author Gregory Morse
 */
public class A131163 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131163() {
    super(18, Traversal.ENIPS_SPINE);
  }
}
