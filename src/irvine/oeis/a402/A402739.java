package irvine.oeis.a402;

import irvine.oeis.a001.A001221;
import irvine.oeis.a117.A117494;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402739 Number of numbers k &lt; n not dividing n such that gcd(n,k) is prime.
 * @author Gregory Morse
 */
public class A402739 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402739() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A117494(), new A001221());
  }
}
