package irvine.oeis.a246;

import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A246203 Permutation of natural numbers: a(n) = A246201(A193231(n)).
 * @author Gregory Morse
 */
public class A246203 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A246203() {
    super(1, new A246201(), new A193231());
  }
}
