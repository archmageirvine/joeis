package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123695 Signature permutation of a nonrecursive Catalan automorphism: row 1653002 of table A089840.
 * @author Gregory Morse
 */
public class A123695 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123695() {
    super(A123695::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (s.cdr().isPair()) {
      return local(12, s);
    }
    return s.car().isPair() ? SExpression.cons(local(12, s.car()), s.cdr()).exch() : s;
  }
}
