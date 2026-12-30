package irvine.oeis.a127;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A127287 Signature-permutation of a Catalan automorphism: composition of A127285 and A057508.
 * @author Gregory Morse
 */
public class A127287 extends CatalanTreePermutation {

  // The initial reversal cancels the first reversal along the spine.
  private static SExpression transform(final SExpression s) {
    return s.isPair() ? SExpression.cons(s.car(), transform(s.cdr().reverse())) : s;
  }

  /** Construct the sequence. */
  public A127287() {
    super(A127287::transform, Traversal.LOCAL);
  }
}
