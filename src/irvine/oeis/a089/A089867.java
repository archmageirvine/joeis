package irvine.oeis.a089;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a085.A085169;

/**
 * A089867 Permutation of natural numbers induced by the Catalan bijection gma089867 acting on the parenthesizations/binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089867 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A089867() {
    super(s -> s.isPair() ? SExpression.cons(A085169.s085169(s.car()), s.cdr()) : s, Traversal.LOCAL);
  }
}
