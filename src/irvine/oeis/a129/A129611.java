package irvine.oeis.a129;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A129611 Signature-permutation of a Catalan automorphism, row 169 of A089840.
 * @author Gregory Morse
 */
public class A129611 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129611() {
    super(A129611::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() ? local(15, SExpression.cons(s.car(), local(21, s.cdr()))) : s;
  }
}
