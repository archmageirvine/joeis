package irvine.oeis.a293;

import irvine.oeis.a000.A000188;
import irvine.oeis.a292.A292270;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A293219 a(n) = A000188(A292270(n)).
 * @author Gregory Morse
 */
public class A293219 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A293219() {
    super(0, new A000188(), new A292270());
  }
}
