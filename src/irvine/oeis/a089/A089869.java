package irvine.oeis.a089;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a085.A085169;

/**
 * A089869 Permutation of natural numbers induced by the Catalan bijection gma089869 acting on the parenthesizations/binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089869 extends CatalanTreePermutation {

  private static SExpression transform(final SExpression s) {
    final SExpression result = new SExpression();
    for (final SExpression t : s) {
      result.add(A085169.s085169(t));
    }
    return result;
  }

  /** Construct the sequence. */
  public A089869() {
    super(A089869::transform, Traversal.LOCAL);
  }
}
