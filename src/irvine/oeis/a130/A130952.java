package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130952 Signature permutation of a Catalan automorphism: row 9 of A130403.
 * @author Gregory Morse
 */
public class A130952 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130952() {
    super(9, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
