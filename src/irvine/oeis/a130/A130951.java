package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130951 Signature permutation of a Catalan automorphism: row 11 of A130402.
 * @author Gregory Morse
 */
public class A130951 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130951() {
    super(11, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
