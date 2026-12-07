package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a072.A072796;
import irvine.oeis.a072.A072797;

/**
 * A123498 Signature permutation of a nonrecursive Catalan automorphism: row 1654249 of table A089840.
 * @author Gregory Morse
 */
public class A123498 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123498() {
    super(A123498::transform, Traversal.LOCAL);
  }

  static SExpression transform(final SExpression s) {
    if (s.isPair() && s.cdr().isPair()) {
      final SExpression right = s.cdr();
      if (right.car().isPair()) {
        return SExpression.cons(SExpression.cons(s.car(), SExpression.cons(
          right.car().car(), right.cdr())), right.car().cdr());
      }
      return A072796.s072796(s);
    }
    return A072797.s072797(s);
  }
}
