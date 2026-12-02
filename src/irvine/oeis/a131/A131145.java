package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131145 Signature permutation of a Catalan automorphism: row 5 of A122285.
 * @author Gregory Morse
 */
public class A131145 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131145() {
    super(5, Traversal.ENIPS_SPINE);
  }
}
