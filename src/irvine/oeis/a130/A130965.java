package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130965 Signature permutation of a Catalan automorphism: row 20 of A130402.
 * @author Gregory Morse
 */
public class A130965 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130965() {
    super(20, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
