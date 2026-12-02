package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130954 Signature permutation of a Catalan automorphism: row 18 of A130403.
 * @author Gregory Morse
 */
public class A130954 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130954() {
    super(18, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
