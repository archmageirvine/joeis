package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A110542 Row sums of number triangle A110541.
 * @author Gregory Morse
 */
public class A110542 extends Sequence0 {

  private final List<List<Z>> mCoefficients = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    Z total = Z.valueOf(n + 1L); // Contributions with t = 0.
    // Summing over j in the double binomial formula gives
    // binomial(k*t,t)*x^(k+2*t)/(1-x)^(k*t+1) for each k,t.
    for (int k = 1; k + 2 <= n; ++k) {
      if (mCoefficients.size() < k) {
        mCoefficients.add(new ArrayList<>());
      }
      final List<Z> coefficients = mCoefficients.get(k - 1);
      for (int t = 1; t <= (n - k) / 2; ++t) {
        final int m = n - k - 2 * t;
        final long kt = (long) k * t;
        final Z term;
        if (m == 0) {
          term = Functions.BINOMIAL.z(kt, t);
          coefficients.add(term);
        } else {
          term = coefficients.get(t - 1).multiply(kt + m).divide(m);
          coefficients.set(t - 1, term);
        }
        total = total.add(term);
      }
    }
    return total;
  }

  /** Construct the sequence. */
  public A110542() {
    super();
  }
}
