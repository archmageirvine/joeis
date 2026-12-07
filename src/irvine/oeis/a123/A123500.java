package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123500 Signature permutation of a nonrecursive Catalan automorphism: rotate a binary tree right if possible, otherwise apply *A089859.
 * otherwise apply *A089859.
 * @author Gregory Morse
 */
public class A123500 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123500() {
    super(A123500::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() && s.car().isPair() ? SExpression.robr(s) : local(15, s);
  }
}
