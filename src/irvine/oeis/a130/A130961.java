package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130961 Signature permutation of a Catalan automorphism: row 18 of A130402.
 * @author Gregory Morse
 */
public class A130961 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130961() {
    super(18, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
