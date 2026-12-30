package irvine.oeis.a001;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000084;

/**
 * A001574 Colored series-parallel networks.
 * @author Gregory Morse
 */
public class A001574 extends Sequence1 {

  // With q colors available, P = 1 + q*x + 2*sum_{n>=2} a(n)*x^n
  // is the Euler transform of a, with a(1) = q. Use its logarithmic derivative.
  private static final class Colored extends Sequence1 {
    private final List<Z> mA = new ArrayList<>();
    private final List<Z> mSums = new ArrayList<>();

    private Colored(final int colors) {
      mA.add(Z.valueOf(colors));
      mSums.add(Z.ZERO);
    }

    @Override
    public Z next() {
      final int n = mSums.size();
      Z proper = Z.ZERO;
      for (int d = 1; d <= n / 2; ++d) {
        if (n % d == 0) {
          proper = proper.add(mA.get(d - 1).multiply(d));
        }
      }
      if (n > 1) {
        Z sum = proper.add(mSums.get(n - 1).multiply(mA.get(0)));
        for (int j = 1; j < n - 1; ++j) {
          sum = sum.add(mSums.get(j).multiply(mA.get(n - j - 1)).multiply2());
        }
        mA.add(sum.divide(n));
      }
      final Z a = mA.get(n - 1);
      mSums.add(proper.add(a.multiply(n)));
      return n == 1 ? a : a.multiply2();
    }
  }

  private final Sequence[] mCounts;

  protected A001574(final int colors) {
    mCounts = new Sequence[colors];
    mCounts[0] = new A000084();
    for (int k = 1; k < colors; ++k) {
      mCounts[k] = new Colored(k + 1);
    }
  }

  /** Construct the sequence. */
  public A001574() {
    this(2);
  }

  @Override
  public Z next() {
    // Include only networks using every color.
    Z sum = Z.ZERO;
    for (int k = 1; k <= mCounts.length; ++k) {
      sum = sum.signedAdd(((mCounts.length - k) & 1) == 0, mCounts[k - 1].next().multiply(Binomial.binomial(mCounts.length, k)));
    }
    return sum;
  }
}
