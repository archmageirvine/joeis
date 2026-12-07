package irvine.oeis.a123;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A123492 An involution of nonnegative integers: signature permutation of a nonrecursive Catalan automorphism which swaps the sides of a binary tree if the left subtree of either the left or right hand side toplevel subtree is not empty and otherwise keeps the binary tree intact.
 * swaps the sides of a binary tree if the left subtree of either the left or right hand side toplevel subtree is
 * not empty and otherwise keeps the binary tree intact.
 * @author Gregory Morse
 */
public class A123492 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123492() {
    super(A123492::transform, Traversal.LOCAL);
  }

  static SExpression transform(final SExpression s) {
    return s.isPair() && ((s.car().isPair() && s.car().car().isPair()) || (s.cdr().isPair() && s.cdr().car().isPair()))
      ? s.exch() : s;
  }
}
