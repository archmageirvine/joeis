package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131149 Signature permutation of a Catalan automorphism: row 9 of A122285.
 * @author Gregory Morse
 */
public class A131149 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131149() {
    super(9, Traversal.ENIPS_SPINE);
  }
}
