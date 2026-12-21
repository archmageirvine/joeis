package irvine.oeis.a397;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A397938 Expansion of e.g.f. 1/(cosh(x) - x).
 * @author Gregory Morse
 */
public class A397938 extends CachedSequence {

  /** Construct the sequence. */
  public A397938() {
    super(0, Long.class, (self, n) -> n == 0 ? Z.ONE : self.a(n - 1).multiply(n)
      .subtract(Integers.SINGLETON.sum(1, n / 2, j -> Binomial.binomial(n, 2 * j).multiply(self.a(n - 2 * j)))));
  }
}
