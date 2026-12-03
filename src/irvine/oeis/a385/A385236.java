package irvine.oeis.a385;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001481;
import irvine.oeis.a064.A064876;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A385236 Largest x such that x^2+y^2 = A001481(n), x and y are nonnegative integers.
 * @author Gregory Morse
 */
public class A385236 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A385236() {
    super(1, DirectSequence.create(new A064876()), new A001481());
  }
}
