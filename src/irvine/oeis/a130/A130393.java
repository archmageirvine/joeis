package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130393 Signature permutation of a Catalan automorphism: row 13 of A130400.
 * @author Gregory Morse
 */
public class A130393 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130393() {
    super(13, Traversal.INORDER);
  }
}
