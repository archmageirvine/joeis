package irvine.oeis.a345;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A345179 a(1) = 1; a(n) = Sum_{d|n, d &lt; n} binomial(n/d,d) * a(d).
 * @author Gregory Morse
 */
public class A345179 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>(List.of(Z.ZERO));

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int d = 1; d <= n / 2 && d <= n / d; ++d) {
      if (n % d == 0) {
        sum = sum.add(Functions.BINOMIAL.z(n / d, d).multiply(mA.get(d)));
      }
    }
    mA.add(sum);
    return sum;
  }
}
