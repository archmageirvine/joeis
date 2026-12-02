package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130959 Signature permutation of a Catalan automorphism: row 16 of A130402.
 * @author Gregory Morse
 */
public class A130959 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130959() {
    super(16, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
