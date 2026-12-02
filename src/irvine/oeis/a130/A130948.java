package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130948 Signature permutation of a Catalan automorphism: row 11 of A130403.
 * @author Gregory Morse
 */
public class A130948 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130948() {
    super(11, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
