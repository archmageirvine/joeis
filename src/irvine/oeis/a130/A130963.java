package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130963 Signature permutation of a Catalan automorphism: row 19 of A130402.
 * @author Gregory Morse
 */
public class A130963 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130963() {
    super(19, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
