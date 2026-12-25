package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Greedy and minimum-length representations using Jacobsthal numbers.
 * @author Gregory Morse
 */
public final class JacobsthalRepresentations {

  private JacobsthalRepresentations() { }

  /**
   * Greatest Jacobsthal index with value at most n.
   * @param n nonnegative integer
   * @return largest index
   */
  public static int largest(final Z n) {
    return n.multiply(3).add(1).bitLength() - 1;
  }

  /**
   * Evaluate the greedy digits in the specified radix (1 gives their sum).
   * @param n nonnegative integer
   * @param radix output radix
   * @return encoded digits
   */
  public static Z greedy(final Z n, final int radix) {
    Z value = Z.ZERO;
    Z remaining = n;
    while (!remaining.isZero()) {
      final int k = largest(remaining);
      final Z[] division = remaining.divideAndRemainder(Functions.JACOBSTHAL.z(k));
      value = value.add(radix == 1 ? division[0] : division[0].multiply(Z.valueOf(radix).pow(k - 2)));
      remaining = division[1];
    }
    return value;
  }

  /**
   * Number of trailing zero digits in the greedy representation.
   * @param n positive integer
   * @return trailing zeros
   */
  public static int trailingZeros(final Z n) {
    Z remaining = n;
    int k = 2;
    while (!remaining.isZero()) {
      k = largest(remaining);
      remaining = remaining.mod(Functions.JACOBSTHAL.z(k));
    }
    return k - 2;
  }

  /** Incremental minimum-length representations, with ties favoring larger first coins. */
  public static final class Minimum {

    private final ArrayList<Integer> mCost = new ArrayList<>(List.of(0));
    private final ArrayList<Integer> mChoice = new ArrayList<>(List.of(0));
    private final ArrayList<Integer> mCoins = new ArrayList<>(List.of(0, 1, 1));
    private Z mNextCoin = Functions.JACOBSTHAL.z(3);

    /** Construct a table with just the empty representation. */
    public Minimum() { }

    private void extend(final int n) {
      for (int j = mCost.size(); j <= n; ++j) {
        if (mNextCoin.compareTo(Z.valueOf(j)) <= 0) {
          mCoins.add(mNextCoin.intValueExact());
          mNextCoin = Functions.JACOBSTHAL.z(mCoins.size());
        }
        int cost = 1 + mCost.get(j - 1);
        int choice = 2;
        for (int k = 3; k < mCoins.size(); ++k) {
          final int candidate = 1 + mCost.get(j - mCoins.get(k));
          if (candidate <= cost) {
            cost = candidate;
            choice = k;
          }
        }
        mCost.add(cost);
        mChoice.add(choice);
      }
    }

    /**
     * Minimum number of coins that sum to n.
     * @param n argument
     * @return minimum length
     */
    public int count(final int n) {
      extend(n);
      return mCost.get(n);
    }

    /**
     * Index of the largest first coin in any minimum-length representation.
     * @param n argument
     * @return largest optimal index
     */
    public int choice(final int n) {
      extend(n);
      return mChoice.get(n);
    }
  }
}
