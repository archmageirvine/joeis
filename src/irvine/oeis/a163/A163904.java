package irvine.oeis.a163;

import irvine.oeis.a054.A054238;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163904
 * @author Gregory Morse
 */
public class A163904 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163904() {
    super(0, new A163890(), new A054238());
  }
}
