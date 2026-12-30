package irvine.oeis.a127;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A127285 Signature-permutation of a Catalan automorphism: SPINE-transformation of *A057508.
 * @author Gregory Morse
 */
public class A127285 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A127285() {
    super(SExpression::reverse, Traversal.SPINE);
  }
}
