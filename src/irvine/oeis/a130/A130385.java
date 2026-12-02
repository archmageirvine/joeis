package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130385 Signature permutation of a Catalan automorphism: row 6 of A130400.
 * @author Gregory Morse
 */
public class A130385 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130385() {
    super(6, Traversal.INORDER);
  }
}
