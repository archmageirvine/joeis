package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130935 Signature permutation of a Catalan automorphism: row 2 of A130402.
 * @author Gregory Morse
 */
public class A130935 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130935() {
    super(2, Traversal.ENIPS_REFLECTED_SPINE);
  }
}
