package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A130374 Signature permutation of a Catalan automorphism: flip the positions of even- and odd-indexed elements at the top level of the list, leaving the last element in place if the length (A057515(n)) is odd.
 * the top level of the list, leaving the last element in place if the length (A057515(n)) is odd.
 * @author Gregory Morse
 */
public class A130374 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130374() {
    super(A130374::transform, Traversal.LOCAL);
  }

  static SExpression transform(final SExpression s) {
    return s.isPair() && s.cdr().isPair()
      ? SExpression.cons(s.cdr().car(), SExpression.cons(s.car(), transform(s.cdr().cdr())))
      : s;
  }
}
