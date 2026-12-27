package irvine.oeis.a262;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A262694 Least monotonic left inverse for A259934.
 * @author Gregory Morse
 */
public class A262694 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A262694() {
    super(0, (self, n) -> self.a(n - 1).add(self.s(0)), "0", new A262693());
  }
}
