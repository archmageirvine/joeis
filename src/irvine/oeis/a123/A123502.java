package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123502 Signature permutation of a Catalan automorphism: first recurse into the left subtree of the right hand side subtree of a binary tree and after that apply *A123498 at the root.
 * side subtree of a binary tree and after that apply *A123498 at the root.
 * @author Gregory Morse
 */
public class A123502 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123502() {
    super(A123498::transform, Traversal.RIGHT_LEFT_POSTORDER);
  }
}
