package irvine.oeis.a154;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A154457 Signature-permutation of a Catalan bijection induced by wreath recursion a=s(b,c), b=s(c,a), c=(c,c), starting from state b.
 * @author Gregory Morse
 */
public class A154457 extends CatalanTreePermutation {

  private static SExpression transform(final SExpression s, final boolean right) {
    if (!s.isPair()) {
      return s;
    }
    return right
      ? SExpression.cons(transform(s.cdr(), false), s.car())
      : SExpression.cons(s.cdr(), transform(s.car(), true));
  }

  /** Construct the sequence. */
  public A154457() {
    super(s -> transform(s, true), Traversal.LOCAL);
  }
}
