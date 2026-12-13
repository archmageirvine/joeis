package irvine.oeis.a163;

import irvine.oeis.a000.A000695;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163482
 * @author Gregory Morse
 */
public class A163482 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163482() {
    super(0, new A163355(), new A000695());
  }
}
