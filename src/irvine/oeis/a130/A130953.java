package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130953 Signature permutation of a Catalan automorphism: row 13 of A130402.
 * @author Gregory Morse
 */
public class A130953 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130953() {
    super(13, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
