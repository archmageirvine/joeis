package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130949 Signature permutation of a Catalan automorphism: row 10 of A130402.
 * @author Gregory Morse
 */
public class A130949 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130949() {
    super(10, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
