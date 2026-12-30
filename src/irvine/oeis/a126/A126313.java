package irvine.oeis.a126;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a125.A125974;

/**
 * A126313 Signature-permutation of a Catalan automorphism: composition of A069772 and A125976.
 * @author Gregory Morse
 */
public class A126313 extends CatalanTreePermutation {

  static SExpression reflect(final SExpression s) {
    return A126315.half(s).deepReverse();
  }

  /** Construct the sequence. */
  public A126313() {
    super(s -> reflect(SExpression.binexp2pars(A125974.transform(s.toZ()))), Traversal.LOCAL);
  }
}
