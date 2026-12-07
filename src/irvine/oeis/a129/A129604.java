package irvine.oeis.a129;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A129604 Signature-permutation of a Catalan automorphism, row 1654720 of A089840.
 * @author Gregory Morse
 */
public class A129604 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A129604() {
    super(A129604::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return s.isPair() ? SExpression.cons(local(1, s.cdr()), local(1, s.car())) : s;
  }
}
