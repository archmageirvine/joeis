package irvine.oeis.a125;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A125981 Signature-permutation of Deutsch's 2000 bijection on ordered trees.
 * @author Gregory Morse
 */
public class A125981 extends CatalanTreePermutation {

  static SExpression transform(final SExpression s) {
    if (!s.isPair()) {
      return new SExpression();
    }
    final SExpression result = transform(s.car());
    final SExpression branch = new SExpression();
    for (final SExpression t : s.cdr()) {
      branch.add(transform(t));
    }
    result.add(branch);
    return result;
  }

  /** Construct the sequence. */
  public A125981() {
    super(A125981::transform, Traversal.LOCAL);
  }
}
