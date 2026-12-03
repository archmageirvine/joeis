package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a072.A072796;
import irvine.oeis.a072.A072797;

/**
 * A123497 Signature permutation of a nonrecursive Catalan automorphism: row 1655089 of table A089840.
 * @author Gregory Morse
 */
public class A123497 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123497() {
    super(A123497::transform, Traversal.LOCAL);
  }

  static SExpression transform(final SExpression s) {
    if (s.isPair() && s.car().isPair()) {
      final SExpression left = s.car();
      if (left.cdr().isPair()) {
        return SExpression.cons(left.car(), SExpression.cons(
          SExpression.cons(left.cdr().car(), s.cdr()), left.cdr().cdr()));
      }
      return A072797.s072797(s);
    }
    return A072796.s072796(s);
  }
}
