package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130939 Signature permutation of a Catalan automorphism: row 5 of A130402.
 * @author Gregory Morse
 */
public class A130939 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130939() {
    super(5, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
