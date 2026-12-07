package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130931 Signature permutation of a Catalan automorphism: row 19 of A130400.
 * @author Gregory Morse
 */
public class A130931 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130931() {
    super(19, Traversal.INORDER);
  }
}
