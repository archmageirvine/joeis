package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130936 Signature permutation of a Catalan automorphism: row 2 of A130403.
 * @author Gregory Morse
 */
public class A130936 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130936() {
    super(2, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
