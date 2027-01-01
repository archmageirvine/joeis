package irvine.oeis.a400;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A400225 G.f.: 1 = Sum_{n&gt;=0} a(n) * x^n / (1 + 2^n*x)^(2^n).
 * @author Gregory Morse
 */
public class A400225 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 0; k < n; ++k) {
      final Z coeff = Binomial.binomial(Z.ONE.shiftLeft(k).add(n - k - 1), n - k).shiftLeft((long) k * (n - k));
      sum = sum.signedAdd(((n - k) & 1) != 0, mA.get(k).multiply(coeff));
    }
    mA.add(sum);
    return sum;
  }
}
