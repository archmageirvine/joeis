package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a120.A120705;

/**
 * A130925 Signature permutation of a Catalan automorphism: Inverse FORK-transform of automorphism *A120706.
 * @author Gregory Morse
 */
public class A130925 extends CatalanTreePermutation {

  private static SExpression transform(final SExpression s) {
    final SExpression t = A120705.backward(s);
    return t.isPair() ? SExpression.cons(A120705.forward(t.car()), A120705.forward(t.cdr())) : t;
  }

  /** Construct the sequence. */
  public A130925() {
    super(A130925::transform, Traversal.LOCAL);
  }
}
