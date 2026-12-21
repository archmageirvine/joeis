package irvine.oeis.a246;

import irvine.oeis.a064.A064989;
import irvine.oeis.a227.A227413;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A246364 Permutation of natural numbers: a(n) = A064216(A227413(n)).
 * @author Gregory Morse
 */
public class A246364 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A246364() {
    super(1, new A064989(), new SimpleTransformSequence(1, new A227413(), v -> v.multiply2().subtract(1)));
  }
}
