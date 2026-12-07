package irvine.oeis.a154;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A154124 Signature permutation of a Catalan bijection: row 3748 of A089840.
 * @author Gregory Morse
 */
public class A154124 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A154124() {
    super(A154124::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    return s.cdr().isPair() && s.cdr().car().isPair()
      ? SExpression.cons(s.car(), local(17, s.cdr())) : local(6, s);
  }
}
