package irvine.oeis.a154;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A154121 Signature permutation of a Catalan bijection: row 3655 of A089840.
 * @author Gregory Morse
 */
public class A154121 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A154121() {
    super(A154121::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() ? SExpression.cons(s.car(), local(12, s.cdr())) : s;
  }
}
