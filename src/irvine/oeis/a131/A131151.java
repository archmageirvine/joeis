package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131151 Signature permutation of a Catalan automorphism: row 10 of A122285.
 * @author Gregory Morse
 */
public class A131151 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131151() {
    super(10, Traversal.ENIPS_SPINE);
  }
}
