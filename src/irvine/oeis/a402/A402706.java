package irvine.oeis.a402;

import irvine.oeis.a048.A048250;
import irvine.oeis.a390.A390806;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A402706 Sum of the numbers k &lt; n not dividing n such that gcd(k,n) is squarefree.
 * @author Gregory Morse
 */
public class A402706 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A402706() {
    super(1, (self, n) -> self.s(0).subtract(self.s(1)), "", new A390806(), new A048250());
  }
}
