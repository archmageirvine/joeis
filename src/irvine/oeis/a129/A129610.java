package irvine.oeis.a129;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A129610 Signature-permutation of a Catalan automorphism, row 65352 of A089840.
 * @author Gregory Morse
 */
public class A129610 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129610() {
    super(A129610::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    final SExpression t = local(17, s);
    return SExpression.cons(t.car(), local(12, t.cdr()));
  }
}
