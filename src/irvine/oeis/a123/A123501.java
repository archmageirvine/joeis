package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123501 Signature permutation of a Catalan automorphism: apply *A123497 at the root, then recurse into the left subtree of the right hand side subtree of a binary tree.
 * subtree of the right hand side subtree of a binary tree.
 * @author Gregory Morse
 */
public class A123501 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123501() {
    super(A123497::transform, Traversal.RIGHT_LEFT_PREORDER);
  }
}
