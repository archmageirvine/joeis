package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130383 Signature permutation of a Catalan automorphism: row 5 of A130400.
 * @author Gregory Morse
 */
public class A130383 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130383() {
    super(5, Traversal.INORDER);
  }
}
