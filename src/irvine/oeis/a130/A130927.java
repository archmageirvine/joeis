package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130927 Signature permutation of a Catalan automorphism: row 16 of A130400.
 * @author Gregory Morse
 */
public class A130927 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130927() {
    super(16, Traversal.INORDER);
  }
}
