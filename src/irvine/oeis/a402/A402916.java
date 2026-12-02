package irvine.oeis.a402;

import irvine.oeis.a000.A000203;
import irvine.oeis.a057.A057660;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402916 a(n) = Sum_{d|n} d * (phi(d)-1).
 * @author Gregory Morse
 */
public class A402916 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402916() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A057660(), new A000203());
  }
}
