package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087868 a(n) = abs(abs(prime(n)-a(n-1)) + abs(prime(n)-a(n-2)) + abs(prime(n)-a(n-3)) - abs(prime(n)-a(n-4))).
 * @author Sean A. Irvine
 */
public class A087868 extends CachedSequence {

  /** Construct the sequence. */
  public A087868() {
    super(1, Long.class, (self, n) -> {
      if (n <= 3) {
        return Z.ONE;
      }
      final Z p = Functions.PRIME.z(n);
      return p.subtract(self.a(n - 1)).abs().add(p.subtract(self.a(n - 2)).abs()).add(p.subtract(self.a(n - 3)).abs()).subtract(p.subtract(self.a(n - 4)).abs()).abs();
    });
  }
}
