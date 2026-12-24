package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087869 a(n) = abs(abs(prime(n)-a(n-1)) + abs(prime(n)-a(n-2)) + abs(prime(n)-a(n-3)) - abs(prime(n)-a(n-4)) - abs(prime(n)-a(n-5))).
 * @author Sean A. Irvine
 */
public class A087869 extends CachedSequence {

  /** Construct the sequence. */
  public A087869() {
    super(1, Long.class, (self, n) -> {
      if (n <= 4) {
        return Z.ONE;
      }
      final Z p = Functions.PRIME.z(n);
      return p.subtract(self.a(n - 1)).abs().add(p.subtract(self.a(n - 2)).abs()).add(p.subtract(self.a(n - 3)).abs()).subtract(p.subtract(self.a(n - 4)).abs()).subtract(p.subtract(self.a(n - 5)).abs()).abs();
    });
  }
}
