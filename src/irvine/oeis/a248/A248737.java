package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A248737 a(0) = 0; a(n) = smallest k such that gcd(a(n-k), n) is not 1.
 * @author Gregory Morse
 */
public class A248737 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A248737() {
    super(0, (self, n) -> {
      long k = 1;
      while (k < n && self.a(n - k).gcd(Z.valueOf(n)).isOne()) {
        ++k;
      }
      return Z.valueOf(k);
    }, "0");
  }
}
