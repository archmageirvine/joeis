package irvine.oeis.a113;

import irvine.math.z.Integers;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A113208 Half-fixed-point of ascending descending base exponent transform.
 * @author Gregory Morse
 */
public class A113208 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A113208() {
    super(1, (self, n) -> Integers.SINGLETON.sum(2, n - 1, k -> self.a(k).pow(self.a(n - k + 1))).add(1), "1");
  }
}
