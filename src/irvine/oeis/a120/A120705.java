package irvine.oeis.a120;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A120705 Permutation of natural numbers induced by the Catalan bijection gma120705 acting on the binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A120705 extends CatalanTreePermutation {

  /**
   * Apply the bijection on a tree.
   * @param s input tree
   * @return transformed tree
   */
  public static SExpression forward(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (!s.car().isPair()) {
      return SExpression.cons(forward(s.cdr()), s.car());
    }
    return SExpression.cons(forward(s.caar()), SExpression.cons(backward(s.cdar()), forward(s.cdr())));
  }

  /**
   * Apply the inverse bijection on a tree.
   * @param s input tree
   * @return transformed tree
   */
  public static SExpression backward(final SExpression s) {
    if (!s.isPair()) {
      return s;
    }
    if (!s.cdr().isPair()) {
      return SExpression.cons(s.cdr(), backward(s.car()));
    }
    return SExpression.cons(SExpression.cons(backward(s.car()), forward(s.cadr())), backward(s.cddr()));
  }

  /** Construct the sequence. */
  public A120705() {
    super(A120705::forward, Traversal.LOCAL);
  }
}
