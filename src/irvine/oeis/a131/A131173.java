package irvine.oeis.a131;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A131173 Signature permutation of a self-inverse Catalan automorphism: row 7 of A122285 and A122286.
 * @author Gregory Morse
 */
public class A131173 extends CatalanTreePermutation {

  private static SExpression transform(final SExpression s) {
    final SExpression result = new SExpression();
    for (int k = 0; k < s.size(); ++k) {
      result.add((k & 1) == 0 ? s.get(k).exch() : s.get(k));
    }
    return result;
  }

  /** Construct the sequence. */
  public A131173() {
    super(A131173::transform, Traversal.LOCAL);
  }
}
