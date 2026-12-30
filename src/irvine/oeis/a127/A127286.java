package irvine.oeis.a127;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A127286 Signature-permutation of a Catalan automorphism: ENIPS-transformation of *A057508.
 * @author Gregory Morse
 */
public class A127286 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A127286() {
    super(SExpression::reverse, Traversal.ENIPS);
  }
}
