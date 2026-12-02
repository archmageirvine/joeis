package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130929 Signature permutation of a Catalan automorphism: row 18 of A130400.
 * @author Gregory Morse
 */
public class A130929 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130929() {
    super(18, Traversal.INORDER);
  }
}
