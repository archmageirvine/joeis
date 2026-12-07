package irvine.oeis.a154;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A154126 Self-inverse signature permutation of a Catalan bijection: row 183 of A089840.
 * @author Gregory Morse
 */
public class A154126 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A154126() {
    super(A154126::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() && !(s.car().isPair() && s.cdr().isPair()) ? s.exch() : s;
  }
}
