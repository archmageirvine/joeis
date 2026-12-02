package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130943 Signature permutation of a Catalan automorphism: row 7 of A130402.
 * @author Gregory Morse
 */
public class A130943 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130943() {
    super(7, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
