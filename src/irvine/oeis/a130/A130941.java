package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130941 Signature permutation of a Catalan automorphism: row 6 of A130402.
 * @author Gregory Morse
 */
public class A130941 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130941() {
    super(6, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
