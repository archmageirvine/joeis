package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.a014.A014284;
import irvine.oeis.a062.A062457;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A123213 a(n) = A062457(n) concatenated with A014284(n).
 * @author Gregory Morse
 */
public class A123213 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A123213() {
    super(1, (self, n) -> new Z(self.s(0).toString() + self.s(1)), "", new A062457(), new A014284());
  }
}
