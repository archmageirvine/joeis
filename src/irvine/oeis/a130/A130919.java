package irvine.oeis.a130;

import irvine.lisp.SExpression;
import irvine.oeis.CatalanTreePermutation;

/**
 * A130919 Signature permutation of a Catalan automorphism: DEEPEN-transform of automorphism *A057511.
 * @author Gregory Morse
 */
public class A130919 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130919() {
    super(SExpression::deepRotateLeft, Traversal.DEEPEN);
  }
}
