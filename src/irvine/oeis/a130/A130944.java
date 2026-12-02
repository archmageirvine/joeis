package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130944 Signature permutation of a Catalan automorphism: row 7 of A130403.
 * @author Gregory Morse
 */
public class A130944 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130944() {
    super(7, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
