package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130962 Signature permutation of a Catalan automorphism: row 13 of A130403.
 * @author Gregory Morse
 */
public class A130962 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130962() {
    super(13, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
