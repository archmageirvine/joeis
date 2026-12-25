package irvine.oeis.a377;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.gf.DilatedSeriesPowerSequence;
import java.util.ArrayList;
import java.util.List;

/**
 * A377099 G.f. A(x) satisfies A(x^3)/A(x)^3 = 1 - 3*Sum_{n&gt;=1} x^n/(1 + x^n + x^(2*n)).
 * @author Gregory Morse
 */
public class A377099 extends DilatedSeriesPowerSequence {

  private final List<Long> mWeights = new ArrayList<>();

  /** Construct the sequence. */
  public A377099() {
    super(0, 3, 3);
    mWeights.add(0L);
  }

  @Override
  protected Z right(final int n) {
    long weight = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final long r = d.mod(3);
      weight += r == 1 ? 1 : r == 2 ? -1 : 0;
    }
    mWeights.add(3 * weight);
    Z total = n % 3 == 0 ? coefficient(n / 3, 1) : Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      total = total.add(coefficient(n - j, 3).multiply(mWeights.get(j)));
    }
    return total;
  }
}
