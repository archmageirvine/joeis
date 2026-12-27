package irvine.oeis.a292;

import irvine.oeis.a245.A245612;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A292592 a(n) = A292590(A245612(n)).
 * @author Gregory Morse
 */
public class A292592 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A292592() {
    super(0, new A292590(), new A245612());
  }
}
