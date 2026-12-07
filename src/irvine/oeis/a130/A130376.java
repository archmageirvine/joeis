package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a074.A074686;

/**
 * A130376 Signature permutation of a Catalan automorphism: apply *A074686 after the first nil on the top-level of list, if any present, otherwise leave the structure intact.
 * list, if any present, otherwise leave the structure intact.
 * @author Gregory Morse
 */
public class A130376 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130376() {
    super(A130376::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return A130375.afterFirstNil(s, A074686::s074686);
  }
}
