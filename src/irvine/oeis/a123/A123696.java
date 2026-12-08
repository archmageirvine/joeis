package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123696 Signature permutation of a nonrecursive Catalan automorphism: row 1653063 of table A089840.
 * @author Gregory Morse
 */
public class A123696 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123696() {
    super(A123696::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (s.car().isPair()) {
      return local(17, s);
    }
    return s.cdr().isPair() ? SExpression.cons(s.car(), local(17, s.cdr())).exch() : s;
  }
}
