package irvine.oeis.a126;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a057.A057501;
import irvine.oeis.a125.A125974;

/**
 * A126315 Signature-permutation of a Catalan automorphism: composition of A069771 and A125976.
 * @author Gregory Morse
 */
public class A126315 extends CatalanTreePermutation {

  static SExpression half(final SExpression s) {
    SExpression t = s;
    for (int k = s.countParens() / 2; k > 0; --k) {
      t = A057501.rotateHandshakesP(t);
    }
    return t;
  }

  /** Construct the sequence. */
  public A126315() {
    super(s -> half(SExpression.binexp2pars(A125974.transform(s.toZ()))), Traversal.LOCAL);
  }
}
