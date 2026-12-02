package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130937 Signature permutation of a Catalan automorphism: row 4 of A130402.
 * @author Gregory Morse
 */
public class A130937 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130937() {
    super(4, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
