package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130395 Signature permutation of a Catalan automorphism: row 14 of A130400.
 * @author Gregory Morse
 */
public class A130395 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130395() {
    super(14, Traversal.INORDER);
  }
}
