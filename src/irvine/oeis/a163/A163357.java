package irvine.oeis.a163;

import irvine.oeis.a054.A054238;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163357
 * @author Gregory Morse
 */
public class A163357 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163357() {
    super(0, new A163355(), new A054238());
  }
}
