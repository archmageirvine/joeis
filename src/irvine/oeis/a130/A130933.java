package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130933 Signature permutation of a Catalan automorphism: row 20 of A130400.
 * @author Gregory Morse
 */
public class A130933 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130933() {
    super(20, Traversal.INORDER);
  }
}
