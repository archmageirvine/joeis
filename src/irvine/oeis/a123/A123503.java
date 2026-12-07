package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a072.A072796;

/**
 * A123503 An involution of nonnegative integers: signature permutation of a nonrecursive Catalan automorphism, row 253 of table A089840.
 * 253 of table A089840.
 * @author Gregory Morse
 */
public class A123503 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123503() {
    super(A123503::transform, Traversal.LOCAL);
  }

  static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (s.cdr().isPair()) {
      return A072796.s072796(s);
    }
    return s.car().isPair() ? SExpression.cons(s.car().exch(), s.cdr()) : s;
  }
}
