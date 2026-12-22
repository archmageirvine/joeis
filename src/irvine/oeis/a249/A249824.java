package irvine.oeis.a249;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048673;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A249824 Permutation of natural numbers: a(n) = A078898(A003961(A003961(2*n))).
 * @author Gregory Morse
 */
public class A249824 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A249824() {
    super(1, DirectSequence.create(new A249746()), new A048673());
  }
}
