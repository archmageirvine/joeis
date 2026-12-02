package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130957 Signature permutation of a Catalan automorphism: row 15 of A130402.
 * @author Gregory Morse
 */
public class A130957 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130957() {
    super(15, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
