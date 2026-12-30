package irvine.oeis.a126;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a125.A125974;

/**
 * A126290 Signature-permutation of a Catalan automorphism: A069772-conjugate of A125976.
 * @author Gregory Morse
 */
public class A126290 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A126290() {
    super(s -> A126313.reflect(SExpression.binexp2pars(A125974.transform(A126313.reflect(s).toZ()))), Traversal.LOCAL);
  }
}
