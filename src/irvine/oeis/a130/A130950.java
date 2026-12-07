package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130950 Signature permutation of a Catalan automorphism: row 10 of A130403.
 * @author Gregory Morse
 */
public class A130950 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130950() {
    super(10, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
