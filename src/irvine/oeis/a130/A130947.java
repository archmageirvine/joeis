package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130947 Signature permutation of a Catalan automorphism: row 9 of A130402.
 * @author Gregory Morse
 */
public class A130947 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130947() {
    super(9, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
