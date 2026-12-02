package irvine.oeis.a402;

import irvine.oeis.a008.A008472;
import irvine.oeis.a390.A390801;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402741 Sum of the numbers k &lt; n not dividing n such that gcd(n,k) is prime.
 * @author Gregory Morse
 */
public class A402741 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402741() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A390801(), new A008472());
  }
}
