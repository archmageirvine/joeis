package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123495 Signature permutation of a nonrecursive Catalan automorphism: row 65518 of table A089840.
 * @author Gregory Morse
 */
public class A123495 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123495() {
    super(A123495::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (!s.cdr().isPair()) {
      return s.exch();
    }
    return SExpression.robl(s.car().isPair() ? s.exch() : s);
  }
}
