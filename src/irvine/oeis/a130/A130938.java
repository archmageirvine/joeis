package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130938 Signature permutation of a Catalan automorphism: row 6 of A130403.
 * @author Gregory Morse
 */
public class A130938 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130938() {
    super(6, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
