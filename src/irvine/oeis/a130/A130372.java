package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a074.A074686;

/**
 * A130372 Signature permutation of a Catalan automorphism: apply *A074686 to the last subtree, if the root degree (A057515(n)) is odd.
 * (A057515(n)) is odd.
 * @author Gregory Morse
 */
public class A130372 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130372() {
    super(A130372::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return A130371.onOddLast(s, A074686::s074686);
  }
}
