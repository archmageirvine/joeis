package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131155 Signature permutation of a Catalan automorphism: row 13 of A122285.
 * @author Gregory Morse
 */
public class A131155 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131155() {
    super(13, Traversal.ENIPS_SPINE);
  }
}
