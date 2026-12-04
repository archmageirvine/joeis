package irvine.oeis.a130;

import java.util.function.UnaryOperator;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a074.A074685;

/**
 * A130371 Signature permutation of a Catalan automorphism: apply *A074685 to the last subtree, if the root degree (A057515(n)) is odd.
 * (A057515(n)) is odd.
 * @author Gregory Morse
 */
public class A130371 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130371() {
    super(A130371::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return onOddLast(s, A074685::s074685);
  }

  static SExpression onOddLast(final SExpression s, final UnaryOperator<SExpression> f) {
    return (rootDegree(s) & 1) == 0 ? s : last(s, f);
  }

  private static SExpression last(final SExpression s, final UnaryOperator<SExpression> f) {
    return s.cdr().isPair()
      ? SExpression.cons(s.car(), last(s.cdr(), f))
      : SExpression.cons(f.apply(s.car()), s.cdr());
  }
}
