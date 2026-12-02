package irvine.oeis.a131;

import irvine.oeis.CatalanTreePermutation;

/**
 * A131147 Signature permutation of a Catalan automorphism: row 6 of A122285.
 * @author Gregory Morse
 */
public class A131147 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A131147() {
    super(6, Traversal.ENIPS_SPINE);
  }
}
