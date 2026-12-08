package irvine.oeis.a154;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A154123 Signature permutation of a Catalan bijection: row 3656 of A089840.
 * @author Gregory Morse
 */
public class A154123 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A154123() {
    super(A154123::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    return s.cdr().isPair() && s.cdr().cdr().isPair()
      ? SExpression.cons(s.car(), local(12, s.cdr())) : local(4, s);
  }
}
