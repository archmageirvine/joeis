package irvine.oeis.a229;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A229806 G.f.: Sum_{n&gt;=1} a(n)*x^n / (1 + n*x)^(n^2) = x.
 * @author Gregory Morse
 */
public class A229806 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size() + 1;
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (int k = 1; k < n; ++k) {
      final Z coeff = Functions.BINOMIAL.z((long) k * k + n - k - 1, n - k).multiply(Z.valueOf(k).pow(n - k));
      sum = sum.signedAdd(((n - k) & 1) != 0, mA.get(k - 1).multiply(coeff));
    }
    mA.add(sum);
    return sum;
  }
}
