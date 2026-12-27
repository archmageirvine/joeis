package irvine.oeis.a292;

import irvine.oeis.a245.A245612;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A292593 a(n) = A292591(A245612(n)).
 * @author Gregory Morse
 */
public class A292593 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A292593() {
    super(0, new A292591(), new A245612());
  }
}
