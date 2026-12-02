package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130955 Signature permutation of a Catalan automorphism: row 14 of A130402.
 * @author Gregory Morse
 */
public class A130955 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130955() {
    super(14, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
