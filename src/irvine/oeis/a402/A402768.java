package irvine.oeis.a402;

import irvine.oeis.a000.A000217;
import irvine.oeis.a390.A390806;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402768 Sum of the numbers k in [1..n] such that gcd(n,k) is divisible by a square &gt; 1.
 * @author Gregory Morse
 */
public class A402768 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402768() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A000217(), new A390806());
  }
}
