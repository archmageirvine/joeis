package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130397 Signature permutation of a Catalan automorphism: row 15 of A130400.
 * @author Gregory Morse
 */
public class A130397 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130397() {
    super(15, Traversal.INORDER);
  }
}
