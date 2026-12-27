package irvine.oeis.a126;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A126750 Number of 2-connected (or biconnected) graphs on n nodes with chromatic number 2.
 * @author Sean A. Irvine
 */
public class A126750 extends Sequence1 {

  // Evaluate the cycle index directly at p_j = I(x^j), where I is the
  // compositional inverse of pointed connected bipartite graphs. Keep
  // p_1 = y free at first. B(y,x) and T(x) denote the bicolored graph
  // series for the identity and the transposition of the two colors.
  // The latter has only even cycles, hence no dependence on y.
  private final List<Z[]> mChoose = new ArrayList<>();
  private final List<int[]> mGcd = new ArrayList<>();
  private final List<Z[]> mPowers = new ArrayList<>();
  private final List<Z[][]> mTotals = new ArrayList<>();
  private final List<Z> mAll = new ArrayList<>();
  private final List<Z> mTau = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mLogTau = new ArrayList<>();
  private final List<Z> mLogInv = new ArrayList<>();
  private final List<Block> mBlocks = new ArrayList<>();
  private final List<Z[]> mRows = new ArrayList<>();

  // One block per partition without singletons. Store the coefficients
  // of Product_{d in lambda} I(x^d), starting in degree |lambda|. Adding
  // a smallest part makes the shorter product available by reference.
  private final class Block {
    private final Block mParent;
    private final int mSize;
    private final int mPart;
    private final int mCopies;
    private final int mLength;
    private final Z mPer;
    private final Z mTauWeight;
    private final Z[] mColors;
    private final List<Z> mCoefficients = new ArrayList<>();

    private Block(final Block parent, final int d) {
      mParent = parent;
      mPart = d;
      mSize = parent == null ? 0 : parent.mSize + d;
      mLength = parent == null ? 0 : parent.mLength + 1;
      mCopies = parent == null || d != parent.mPart ? 1 : parent.mCopies + 1;
      mPer = parent == null ? Z.ONE : parent.mPer.multiply((long) d * mCopies);
      mColors = new Z[mLength / 2 + 1];
      Arrays.fill(mColors, Z.ZERO);
      color(this, new int[mLength + 1], 0, 0, Z.ONE);
      if (parent == null) {
        mTauWeight = Z.ONE;
      } else if ((d & 1) == 1 || parent.mTauWeight.isZero()) {
        mTauWeight = Z.ZERO;
      } else {
        int e = 1 + (d + 2) / 4;
        for (Block p = parent; p.mParent != null; p = p.mParent) {
          e += mGcd.get(p.mPart)[d] / 2;
        }
        mTauWeight = parent.mTauWeight.shiftLeft(e);
      }
    }

    // Two cycles in different colors yield gcd(a,b) independent edge
    // orbits. Color equal parts together with a binomial multiplicity.
    // The other half of the counts follows by exchanging the colors.
    private void color(final Block v, final int[] red, final int count, final int exponent, final Z mult) {
      if (v.mParent == null) {
        mColors[count] = mColors[count].add(mult.shiftLeft(exponent));
        return;
      }
      final int d = v.mPart;
      Block next = v;
      for (int j = 0; j < v.mCopies; ++j) {
        next = next.mParent;
      }
      int a = 0;
      int b = 0;
      for (Block p = this; p != v; p = p.mParent) {
        final int g = mGcd.get(d)[p.mPart];
        if (red[p.mLength] != 0) {
          a += g;
        } else {
          b += g;
        }
      }
      for (int i = 0; i <= v.mCopies && i + count < mColors.length; ++i) {
        for (int j = 0; j < v.mCopies; ++j) {
          red[v.mLength - j] = j < i ? 1 : 0;
        }
        final int e = exponent + d * i * (v.mCopies - i) + a * (v.mCopies - i) + b * i;
        color(next, red, count + i, e, mult.multiply(mChoose.get(v.mCopies)[i]));
      }
    }

    private Z term(final int n) {
      final int offset = n - mSize;
      Z c = Z.ZERO;
      if (offset == 0) {
        c = Z.ONE;
      } else if (mParent != null) {
        for (int i = 0; i * mPart <= offset; ++i) {
          final int j = offset - i * mPart;
          final Z t = j == 0 ? Z.ONE : mParent.mCoefficients.get(j);
          if (!t.isZero()) {
            c = c.add(t.multiply(mPowers.get(i + 1)[1]));
          }
        }
      }
      mCoefficients.add(c);
      return c;
    }
  }

  /** Construct the sequence. */
  public A126750() {
    mChoose.add(new Z[]{Z.ONE});
    mGcd.add(new int[]{0});
    mAll.add(Z.ONE);
    mTau.add(Z.ONE);
    mLog.add(Z.ZERO);
    mLogTau.add(Z.ZERO);
    mLogInv.add(Z.ZERO);
    mPowers.add(new Z[]{Z.ONE});
    mTotals.add(new Z[][]{{Z.ONE}});
    mBlocks.add(new Block(null, Integer.MAX_VALUE));
    mBlocks.get(0).term(0);
  }

  private static Z exact(final Z num, final Z den) {
    final Z[] qr = num.divideAndRemainder(den);
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    return qr[0];
  }

  // mPowers[n][j] = [x^n] I^j. For j >= 2 only earlier rows are needed.
  // Group the nonsingleton contributions by total and red cycle counts.
  private void prepare(final int n) {
    final Z[] bin = new Z[n + 1];
    final int[] gcd = new int[n + 1];
    bin[0] = Z.ONE;
    bin[n] = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      gcd[j] = Functions.GCD.i(j, n);
      if (j < n) {
        bin[j] = mChoose.get(n - 1)[j - 1].add(mChoose.get(n - 1)[j]);
      }
    }
    mGcd.add(gcd);
    mChoose.add(bin);
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    for (int j = 2; j <= n; ++j) {
      for (int i = 1; i <= n - j + 1; ++i) {
        row[j] = row[j].add(mPowers.get(i)[1].multiply(mPowers.get(n - i)[j - 1]));
      }
    }
    mPowers.add(row);
    final Z[][] totals = new Z[n / 2 + 1][];
    for (int i = 0; i < totals.length; ++i) {
      totals[i] = new Z[i / 2 + 1];
      Arrays.fill(totals[i], Z.ZERO);
    }
    final Z f = Functions.FACTORIAL.z(n);
    Z tau = Z.ZERO;
    for (int i = 0; i < mBlocks.size(); ++i) {
      final Block b = mBlocks.get(i);
      final int d = n - b.mSize;
      if (d >= 2 && d <= b.mPart) {
        mBlocks.add(new Block(b, d));
      }
      final Z c = b.term(n);
      if (!c.isZero()) {
        final Z w = c.multiply(f.divide(b.mPer));
        final Z[] t = totals[b.mLength];
        for (int r = 0; r < t.length; ++r) {
          t[r] = t[r].add(w.multiply(b.mColors[r]));
        }
        tau = tau.add(w.multiply(b.mTauWeight));
      }
    }
    mTotals.add(totals);
    mTau.add(exact(tau, f));
  }

  // (d+k)! [x^d y^k] B(y,x), inserting a red and b blue singletons.
  private Z coefficient(final int d, final int k) {
    final Z[][] totals = mTotals.get(d);
    Z sum = Z.ZERO;
    for (int j = 0; j < totals.length; ++j) {
      for (int i = 0; i < totals[j].length; ++i) {
        if (!totals[j][i].isZero()) {
          Z t = Z.ZERO;
          for (int a = 0; a <= k; ++a) {
            final int b = k - a;
            t = t.add(mChoose.get(k)[a].shiftLeft(a * b + a * (j - i) + b * i));
          }
          sum = sum.add(t.multiply(totals[j][i]).shiftLeft(2 * i == j ? 0 : 1));
        }
      }
    }
    return sum.multiply(mChoose.get(d + k)[k]);
  }

  // Pointing kills the terms involving p_j for j > 1 in the plethystic
  // logarithm and the entire transposition term. Thus I B_y(I,x) = 2x B(I,x).
  // As B_y(0,0) = 2, this determines the next coefficient of I.
  private void invert(final int n) {
    final Z[] row = new Z[n + 1];
    for (int j = 0; j <= n; ++j) {
      row[j] = coefficient(n - j, j);
    }
    mRows.add(row);
    final Z f = Functions.FACTORIAL.z(n);
    Z a = Z.ZERO;
    Z b = Z.ZERO;
    for (int i = 1; i <= n; ++i) {
      final Z[] t = mRows.get(i - 1);
      Z sum = i == n ? t[0] : Z.ZERO;
      Z der = Z.ZERO;
      for (int j = 1; j <= i; ++j) {
        final Z term = t[j].multiply(mPowers.get(n - i + j)[j]);
        sum = sum.add(term);
        der = der.add(term.multiply(j));
      }
      final Z factor = f.divide(Functions.FACTORIAL.z(i));
      a = a.add(sum.multiply(factor));
      b = b.add(der.multiply(factor));
    }
    final Z h = mAll.get(n - 1).subtract(exact(b, f.multiply2()));
    mPowers.get(n)[1] = h;
    mAll.add(exact(a, f).add(h.multiply2()));
  }

  // n [x^n] log F(x).
  private Z log(final int n, final List<Z> values, final List<Z> logs) {
    Z c = values.get(n).multiply(n);
    for (int j = 1; j < n; ++j) {
      c = c.subtract(logs.get(j).multiply(values.get(n - j)));
    }
    return c;
  }

  @Override
  public Z next() {
    final int n = mAll.size();
    prepare(n);
    invert(n);
    mLog.add(log(n, mAll, mLog));
    mLogTau.add(log(n, mTau, mLogTau));
    if (n == 1) {
      return Z.ZERO;
    }
    Z inv = mPowers.get(n)[1].multiply(n - 1);
    for (int j = 1; j < n - 1; ++j) {
      inv = inv.subtract(mLogInv.get(j).multiply(mPowers.get(n - j)[1]));
    }
    mLogInv.add(inv);
    // Connected bipartite graphs evaluated at I, minus x times the
    // plethystic logarithm of I/x. Even powers of the color swap are
    // the identity, so use B rather than T in those summands.
    Z a = Z.ZERO;
    Z b = Z.ZERO;
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        final int m = n / d;
        a = a.add(mLog.get(m).add(((d & 1) == 1 ? mLogTau : mLog).get(m)).multiply(Functions.MOBIUS.i(d)));
      }
      if ((n - 1) % d == 0) {
        b = b.add(mLogInv.get((n - 1) / d).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return n <= 3 ? Z.ZERO : exact(a, Z.valueOf(2L * n)).subtract(exact(b, Z.valueOf(n - 1)));
  }
}
