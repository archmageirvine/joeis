package irvine.oeis.a307;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307828 Number of integer-sided triangles with perimeter n whose smallest side-length divides n.
 * @author Gregory Morse
 */
public class A307828 extends LambdaSequence {

  /** Construct the sequence. */
  public A307828() {
    super(1, n -> {
      long count = 0;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final long a = d.longValue();
        if (a <= n / 3) {
          count += (n - a) / 2 - Math.max(a, n / 2 + 1 - a) + 1;
        }
      }
      return Z.valueOf(count);
    });
  }
}
