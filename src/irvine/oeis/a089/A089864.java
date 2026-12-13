package irvine.oeis.a089;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A089864 Involution of natural numbers induced by the Catalan automorphism gma089864 acting on the binary trees/parenthesizations encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089864 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089864() {
    super(s -> s.isPair() ? SExpression.cons(exchange(s.car()), exchange(s.cdr())) : s, Traversal.LOCAL);
  }

  private static SExpression exchange(final SExpression s) {
    return s.isPair() ? s.exch() : s;
  }
}
