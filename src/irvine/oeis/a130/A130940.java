package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130940 Signature permutation of a Catalan automorphism: row 5 of A130403.
 * @author Gregory Morse
 */
public class A130940 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130940() {
    super(5, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
