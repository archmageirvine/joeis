package irvine.oeis.a389;

import irvine.oeis.DirectSequence;
import irvine.oeis.a126.A126760;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A389900 a(n) = A126760(A126760(n)).
 * @author Gregory Morse
 */
public class A389900 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A389900() {
    super(0, DirectSequence.create(new A126760()), new A126760());
  }
}
