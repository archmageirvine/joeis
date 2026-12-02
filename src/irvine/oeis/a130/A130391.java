package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130391 Signature permutation of a Catalan automorphism: row 11 of A130400.
 * @author Gregory Morse
 */
public class A130391 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130391() {
    super(11, Traversal.INORDER);
  }
}
