package irvine.oeis.a292;

import irvine.oeis.a000.A000120;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A292594 a(n) = A000120(A292590(n)).
 * @author Gregory Morse
 */
public class A292594 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A292594() {
    super(1, new A000120(), new A292590());
  }
}
