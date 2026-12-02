package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;

/**
 * A130389 Signature permutation of a Catalan automorphism: row 10 of A130400.
 * @author Gregory Morse
 */
public class A130389 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130389() {
    super(10, Traversal.INORDER);
  }
}
