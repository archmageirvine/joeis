package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * A356121 Matula-Goebel number of the rooted binary tree with Colijn-Plazzotta number n.
 * @author Gregory Morse
 */
public class A356121 extends CachedSequence {

  /** Construct the sequence. */
  public A356121() {
    super(1, Long.class, (self, n) -> value(self, n));
  }

  private static Z value(final DirectSequence self, final long n) {
    if (n == 1) {
      return Z.ONE;
    }
    final long m = n - 1;
    long x = (Functions.SQRT.l(8 * m + 1) - 1) / 2;
    if (x * (x + 1) / 2 < m) {
      ++x;
    }
    return Functions.PRIME.z(self.a(x)).multiply(Functions.PRIME.z(self.a(m - x * (x - 1) / 2)));
  }
}
