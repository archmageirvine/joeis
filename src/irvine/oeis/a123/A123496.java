package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123496 Signature permutation of a nonrecursive Catalan automorphism: row 65796 of table A089840.
 * @author Gregory Morse
 */
public class A123496 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123496() {
    super(A123496::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (!s.car().isPair()) {
      return s.exch();
    }
    return s.car().car().isPair() ? SExpression.robr(s).exch() : SExpression.robr(s);
  }
}
