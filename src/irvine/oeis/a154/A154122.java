package irvine.oeis.a154;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A154122 Signature permutation of a Catalan bijection: row 3747 of A089840.
 * @author Gregory Morse
 */
public class A154122 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A154122() {
    super(A154122::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() ? SExpression.cons(s.car(), local(17, s.cdr())) : s;
  }
}
