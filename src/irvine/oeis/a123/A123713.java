package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123713 Signature permutation of a nonrecursive Catalan automorphism: row 1783367 of table A089840.
 * @author Gregory Morse
 */
public class A123713 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123713() {
    super(s -> rotate(s, false), Traversal.LOCAL);
  }

  static SExpression rotate(final SExpression s, final boolean inverse) {
    if (!s.isPair()) {
      return s;
    }
    if (s.car().isPair()) {
      final SExpression a = s.car().car();
      final SExpression b = s.car().cdr();
      final SExpression c = s.cdr();
      return inverse ? SExpression.cons(SExpression.cons(c, a), b) : SExpression.cons(SExpression.cons(b, c), a);
    }
    final SExpression right = s.cdr();
    if (!right.isPair() || !right.car().isPair() || !right.car().car().isPair()
      || !right.car().car().car().isPair()) {
      return s;
    }
    // Rotate the five leaves of the deeply nested left comb in the right subtree.
    final SExpression deep = right.car().car().car();
    final SExpression a = deep.car();
    final SExpression b = deep.cdr();
    final SExpression c = right.car().car().cdr();
    final SExpression d = right.car().cdr();
    final SExpression e = right.cdr();
    return SExpression.cons(s.car(), inverse ? comb(e, a, b, c, d) : comb(b, c, d, e, a));
  }

  private static SExpression comb(final SExpression a, final SExpression b, final SExpression c,
                                  final SExpression d, final SExpression e) {
    return SExpression.cons(SExpression.cons(SExpression.cons(SExpression.cons(a, b), c), d), e);
  }
}
