package irvine.oeis.a129;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A129605 Signature permutation of row 3613 of the Catalan automorphism table.
 * @author Gregory Morse
 */
public class A129605 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129605() {
    super(s -> rotate(s, false), Traversal.LOCAL);
  }

  static SExpression rotate(final SExpression s, final boolean inverse) {
    if (rootDegree(s) < 3) {
      return local(2, s);
    }
    final SExpression a = s.car();
    final SExpression b = s.cdr().car();
    final SExpression c = s.cdr().cdr().car();
    final SExpression tail = s.cdr().cdr().cdr();
    return inverse ? SExpression.cons(c, SExpression.cons(a, SExpression.cons(b, tail)))
      : SExpression.cons(b, SExpression.cons(c, SExpression.cons(a, tail)));
  }
}
