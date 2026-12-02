package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130381 Signature permutation of a Catalan automorphism: row 4 of A130400.
 * @author Gregory Morse
 */
public class A130381 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130381() {
    super(4, Traversal.INORDER);
  }
}
