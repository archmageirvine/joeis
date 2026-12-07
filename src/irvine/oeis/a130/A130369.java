package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A130369 Signature permutation of a Catalan automorphism: apply *A074679 to the root and recurse down the cdr-spine (the right-hand side edge of a binary tree) as long as the binary tree rotation is possible and if the top-level length (A057515(n)) is odd, then apply *A069770 to the last branch-point.
 * spine (the right-hand side edge of a binary tree) as long as the binary tree rotation is possible and if the top-
 * level length (A057515(n)) is odd, then apply *A069770 to the last branch-point.
 * @author Gregory Morse
 */
public class A130369 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130369() {
    super(A130369::transform, Traversal.LOCAL);
  }

  static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (!s.cdr().isPair()) {
      return s.exch();
    }
    final SExpression t = SExpression.robl(s);
    return SExpression.cons(t.car(), transform(t.cdr()));
  }
}
