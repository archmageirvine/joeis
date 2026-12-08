package irvine.oeis.a129;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A129612 Signature-permutation of a Catalan automorphism, row 251 of A089840.
 * @author Gregory Morse
 */
public class A129612 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129612() {
    super(A129612::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    final SExpression t = local(21, s);
    return SExpression.cons(t.car(), local(15, t.cdr()));
  }
}
