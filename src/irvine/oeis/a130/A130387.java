package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130387 Signature permutation of a Catalan automorphism: row 9 of A130400.
 * @author Gregory Morse
 */
public class A130387 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130387() {
    super(9, Traversal.INORDER);
  }
}
