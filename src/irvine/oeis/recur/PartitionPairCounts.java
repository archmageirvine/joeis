package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a059.A059849;

/**
 * Counts of pairs of set partitions by the sizes of their meet and join.
 * @author Gregory Morse
 */
public final class PartitionPairCounts {

  private final A059849 mDiscreteSequence = new A059849();
  private final List<Z> mDiscrete = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mConnected = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mConnectedDiscrete = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z[]> mJoin = new ArrayList<>(List.<Z[]>of(new Z[] {Z.ONE}));
  private final List<Z[]> mDiscreteJoin = new ArrayList<>(List.<Z[]>of(new Z[] {Z.ONE}));

  /** Construct the counts. */
  public PartitionPairCounts() {
    mDiscreteSequence.next();
  }

  private static Z all(final int n) {
    return Functions.BELL.z(n).square();
  }

  private static Z connected(final int n, final List<Z> prior, final List<Z> totals) {
    Z value = totals == null ? all(n) : totals.get(n);
    for (int k = 1; k < n; ++k) {
      value = value.subtract(Binomial.binomial(n - 1, k - 1).multiply(prior.get(k))
        .multiply(totals == null ? all(n - k) : totals.get(n - k)));
    }
    return value;
  }

  private void prepare(final int n) {
    while (mDiscrete.size() <= n) {
      final int k = mDiscrete.size();
      // Collapse every meet block to obtain a pair with discrete meet.
      mDiscrete.add(mDiscreteSequence.next());
      mConnected.add(connected(k, mConnected, null));
      mConnectedDiscrete.add(connected(k, mConnectedDiscrete, mDiscrete));
    }
  }

  /** Count pairs with the specified number of meet blocks. */
  public Z byMeet(final int n, final int k) {
    prepare(k);
    return Functions.STIRLING2.z(n, k).multiply(mDiscrete.get(k));
  }

  /** Count connected pairs with the specified number of meet blocks. */
  public Z connectedByMeet(final int n, final int k) {
    prepare(k);
    return Functions.STIRLING2.z(n, k).multiply(mConnectedDiscrete.get(k));
  }

  private Z[] byJoin(final int n, final boolean discrete) {
    prepare(n);
    final List<Z[]> rows = discrete ? mDiscreteJoin : mJoin;
    final List<Z> connected = discrete ? mConnectedDiscrete : mConnected;
    while (rows.size() <= n) {
      final int k = rows.size();
      final Z[] row = new Z[k + 1];
      row[0] = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        Z total = Z.ZERO;
        for (int i = 1; i <= k - j + 1; ++i) {
          total = total.add(Binomial.binomial(k - 1, i - 1).multiply(connected.get(i)).multiply(rows.get(k - i)[j - 1]));
        }
        row[j] = total;
      }
      rows.add(row);
    }
    return rows.get(n);
  }

  /** Count pairs with a specified number of join blocks. */
  public Z byJoin(final int n, final int j) {
    return byJoin(n, false)[j];
  }

  /** Count pairs with discrete meet and a specified number of join blocks. */
  public Z discreteByJoin(final int n, final int j) {
    return byJoin(n, true)[j];
  }

  /** Count pairs with specified numbers of meet and join blocks. */
  public Z byMeetJoin(final int n, final int k, final int j) {
    return Functions.STIRLING2.z(n, k).multiply(discreteByJoin(k, j));
  }
}
