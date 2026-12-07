package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a072.A072796;

/**
 * A130340 Signature permutation of a Catalan automorphism: swap the two leftmost subtrees of general trees, if the root degree (A057515(n)) is even.
 * root degree (A057515(n)) is even.
 * @author Gregory Morse
 */
public class A130340 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130340() {
    super(A130340::transform, Traversal.LOCAL);
  }

  private static SExpression transform(final SExpression s) {
    return (rootDegree(s) & 1) == 0 ? A072796.s072796(s) : s;
  }
}
