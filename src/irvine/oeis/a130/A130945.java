package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130945 Signature permutation of a Catalan automorphism: row 8 of A130402.
 * @author Gregory Morse
 */
public class A130945 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130945() {
    super(8, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
