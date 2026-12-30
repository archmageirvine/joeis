package irvine.oeis.a089;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A089865 Permutation of natural numbers induced by Catalan Automorphism *A089865 acting on the parenthesizations/binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089865 extends CatalanTreePermutation {

  private static SExpression rotate(final SExpression s) {
    return s.cdr().isPair() ? SExpression.robl(s) : s.exch();
  }

  /** Construct the sequence. */
  public A089865() {
    super(s -> s.isPair() ? SExpression.cons(rotate(s.car()), s.cdr()) : s, Traversal.LOCAL);
  }
}
