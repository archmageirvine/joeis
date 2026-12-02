package irvine.oeis.a400;

import irvine.oeis.a048.A048105;
import irvine.oeis.a063.A063658;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A400373 Number of numbers k &lt; n not dividing n such that gcd(n,k) is divisible by a square &gt; 1.
 * @author Gregory Morse
 */
public class A400373 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A400373() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A063658(), new A048105());
  }
}
