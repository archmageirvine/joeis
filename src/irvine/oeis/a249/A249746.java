package irvine.oeis.a249;

import irvine.oeis.DirectSequence;
import irvine.oeis.a126.A126760;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A249746 Permutation of natural numbers: a(n) = A126760(A249735(n)) = A249824(A064216(n)).
 * @author Gregory Morse
 */
public class A249746 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A249746() {
    super(1, DirectSequence.create(new A126760()), new A249735());
  }
}
