package irvine.oeis.a005;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A005973 Number of connected labeled interval graphs with n nodes.
 * @author Gregory Morse
 */
public class A005973 extends Sequence1 {

  // Hanlon, Counting interval graphs, (4.6)-(4.8) and Theorem 4.
  // All series store factorial-scaled coefficients.
  private final boolean mConnected;
  private final List<Z> mC = new ArrayList<>();
  private final List<Z> mAll = new ArrayList<>();
  private final List<Z> mReciprocal = new ArrayList<>();
  private final List<Z> mF = new ArrayList<>();
  private final List<Z[]> mProducts = new ArrayList<>();

  protected A005973(final boolean connected) {
    mConnected = connected;
    mC.add(Z.ZERO);
    mAll.add(Z.ONE);
    mReciprocal.add(Z.ONE);
    mF.add(Z.ZERO);
    mProducts.add(new Z[0]);
  }

  /** Construct the sequence. */
  public A005973() {
    this(true);
  }

  // With A = exp(C), the scheme identity gives A-1 = F + sum(P_k),
  // where P_0 = F^2 and P_k = (1 + F - exp(-kx)) P_{k-1}.
  private Z products(final int n, final Z[] choose) {
    final Z[] row = new Z[n - 1];
    Z total = Z.ZERO;
    for (int k = 0; k < row.length; ++k) {
      Z sum = Z.ZERO;
      Z power = Z.ONE;
      for (int j = 1; j < n - k; ++j) {
        power = power.multiply(-k);
        final Z prev = k == 0 ? mF.get(n - j) : mProducts.get(n - j)[k - 1];
        sum = sum.add(choose[j].multiply(mF.get(j).subtract(power)).multiply(prev));
      }
      row[k] = sum;
      total = total.add(sum);
    }
    mProducts.add(row);
    return total;
  }

  @Override
  public Z next() {
    final int n = mC.size();
    final Z[] choose = new Z[n];
    // 2(A-1) = 2(exp(x)-1) + exp(x)(A - 1/A - 2C) + sum(P_k).
    // C_n cancels from the parenthesis, so only earlier terms are needed.
    Z direct = Z.ZERO;
    Z inverse = Z.ZERO;
    Z sum = Z.TWO;
    for (int j = 1; j < n; ++j) {
      choose[j] = Binomial.binomial(n, j);
      final Z t = Binomial.binomial(n - 1, j - 1).multiply(mC.get(j));
      direct = direct.add(t.multiply(mAll.get(n - j)));
      inverse = inverse.subtract(t.multiply(mReciprocal.get(n - j)));
      sum = sum.add(choose[j].multiply(mAll.get(j).subtract(mReciprocal.get(j)).subtract(mC.get(j).multiply2())));
    }
    final Z prod = products(n, choose);
    final Z all = sum.add(direct).subtract(inverse).add(prod).divide2();
    final Z connected = all.subtract(direct);
    mC.add(connected);
    mAll.add(all);
    mReciprocal.add(inverse.subtract(connected));
    mF.add(all.subtract(prod));
    return mConnected ? connected : all;
  }
}
