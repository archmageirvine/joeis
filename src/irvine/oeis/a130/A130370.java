package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A130370 Signature permutation of a Catalan automorphism: inverse of *A130369.
 * @author Gregory Morse
 */
public class A130370 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130370() {
    super(A130370::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    return s.car().isPair() ? SExpression.robr(SExpression.cons(s.car(), transform(s.cdr()))) : s.exch();
  }
}
