package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130956 Signature permutation of a Catalan automorphism: row 19 of A130403.
 * @author Gregory Morse
 */
public class A130956 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130956() {
    super(19, Traversal.SPINE_REFLECTED_ENIPS);
  }
}
