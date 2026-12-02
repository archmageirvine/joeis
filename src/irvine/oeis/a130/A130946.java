package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130946 Signature permutation of a Catalan automorphism: row 8 of A130403.
 * @author Gregory Morse
 */
public class A130946 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130946() {
    super(8, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
