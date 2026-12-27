package irvine.oeis.a292;

import irvine.oeis.a000.A000120;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A292595 a(n) = A000120(A292591(n)).
 * @author Gregory Morse
 */
public class A292595 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A292595() {
    super(1, new A000120(), new A292591());
  }
}
