package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a072.A072796;

/**
 * A130339 Signature permutation of a Catalan automorphism: swap the two rightmost subtrees of general trees, if the root degree (A057515(n)) is even.
 * root degree (A057515(n)) is even.
 * @author Gregory Morse
 */
public class A130339 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130339() {
    super(A130339::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return (rootDegree(s) & 1) == 0 ? swapLastTwo(s) : s;
  }

  private static SExpression swapLastTwo(final SExpression s) {
    if (!s.isPair() || !s.cdr().isPair()) {
      return s;
    }
    return s.cdr().cdr().isPair() ? SExpression.cons(s.car(), swapLastTwo(s.cdr())) : A072796.s072796(s);
  }
}
