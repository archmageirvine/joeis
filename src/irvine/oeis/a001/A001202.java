package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A001202 a(1)=0, a(2n) = a(n)+1, a(2n+1) = 10*a(n+1).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A001202 extends CachedSequence {

  /** Construct the sequence. */
  public A001202() {
    super(1, Long.class, (self, n) -> n == 1 ? Z.ZERO : (n & 1) == 0 ? self.a(n / 2).add(1) : self.a(n / 2 + 1).multiply(10));
  }
}
