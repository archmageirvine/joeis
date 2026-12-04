package irvine.oeis.a130;

import java.util.function.UnaryOperator;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a074.A074685;

/**
 * A130375 Signature permutation of a Catalan automorphism: apply *A074685 after the first nil on the top-level of list, if any present, otherwise leave the structure intact.
 * list, if any present, otherwise leave the structure intact.
 * @author Gregory Morse
 */
public class A130375 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130375() {
    super(A130375::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return afterFirstNil(s, A074685::s074685);
  }

  static SExpression afterFirstNil(final SExpression s, final UnaryOperator<SExpression> f) {
    if (!s.isPair()) {
      return s;
    }
    return SExpression.cons(s.car(), s.car().isPair() ? afterFirstNil(s.cdr(), f) : f.apply(s.cdr()));
  }
}
