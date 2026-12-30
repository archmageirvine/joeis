package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a120.A120705;

/**
 * A130923 Signature permutation of a Catalan automorphism: Inverse FORK-transform of automorphism *A120705.
 * @author Gregory Morse
 */
public class A130923 extends CatalanTreePermutation {

  private static SExpression transform(final SExpression s) {
    final SExpression t = A120705.forward(s);
    return t.isPair() ? SExpression.cons(A120705.backward(t.car()), A120705.backward(t.cdr())) : t;
  }

  /** Construct the sequence. */
  public A130923() {
    super(A130923::transform, Traversal.LOCAL);
  }
}
