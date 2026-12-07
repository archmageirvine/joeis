package irvine.oeis.a129;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A129609 Signature-permutation of a Catalan automorphism, row 65167 of A089840.
 * @author Gregory Morse
 */
public class A129609 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129609() {
    super(A129609::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() ? local(12, SExpression.cons(s.car(), local(17, s.cdr()))) : s;
  }
}
