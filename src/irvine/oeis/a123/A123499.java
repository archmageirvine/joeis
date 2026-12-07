package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123499 Signature permutation of a nonrecursive Catalan automorphism: rotate a binary tree left if possible, otherwise apply *A089863.
 * otherwise apply *A089863.
 * @author Gregory Morse
 */
public class A123499 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123499() {
    super(A123499::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() && s.cdr().isPair() ? SExpression.robl(s) : local(21, s);
  }
}
