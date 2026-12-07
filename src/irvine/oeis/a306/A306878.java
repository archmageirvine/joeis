package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a061.A061357;
import irvine.oeis.a291.A291564;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A306878 Number of 0 &lt; k &lt; n such that n-k and n+k are both nonprimes.
 * @author Gregory Morse
 */
public class A306878 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A306878() {
    super(1, (self, n) -> Z.valueOf(n).subtract(1).subtract(self.s(0)).subtract(self.s(1)), "", new A061357(), new A291564());
  }
}
