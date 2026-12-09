package irvine.oeis.a102;

import irvine.oeis.DirectSequence;
import irvine.oeis.a101.A101212;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A102453 A101212(A101212(n)).
 * @author Gregory Morse
 */
public class A102453 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A102453() {
    super(1, DirectSequence.forceCreate(1, new A101212()), new A101212());
  }
}
