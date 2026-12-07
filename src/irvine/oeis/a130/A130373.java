package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A130373 Signature permutation of a Catalan automorphism: flip the positions of even- and odd-indexed elements at the top level of the list, leaving the first element in place if the length (A057515(n)) is odd.
 * the top level of the list, leaving the first element in place if the length (A057515(n)) is odd.
 * @author Gregory Morse
 */
public class A130373 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130373() {
    super(A130373::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return (rootDegree(s) & 1) == 0 ? A130374.transform(s) : SExpression.cons(s.car(), A130374.transform(s.cdr()));
  }
}
