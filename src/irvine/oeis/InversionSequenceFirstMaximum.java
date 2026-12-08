package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Inversion sequences avoiding 120 and optionally a second pattern.
 * The first maximum separates a smaller inversion sequence from a suffix
 * whose alphabet is bounded below by the maximum of the smaller sequence.
 * @author Gregory Morse
 */
public class InversionSequenceFirstMaximum extends Sequence0 {

  /** Optional second pattern. */
  public enum Mode {
    /** No second pattern. */
    P120,
    /** Also avoid 011. */
    P011,
    /** Also avoid 100. */
    P100,
    /** Also avoid 201. */
    P201,
    /** Also avoid 110. */
    P110
  }

  private final Mode mMode;
  private final List<HeadTransfer> mTransfers = new ArrayList<>();
  private final List<Polynomial> mHeads = new ArrayList<>();
  private final List<List<BigInteger>> mTails = new ArrayList<>();
  private final List<List<BigInteger>> mSingleRepeat = new ArrayList<>();
  private final List<List<BigInteger>> mOnto = new ArrayList<>();
  private final List<BigInteger[]> mChoose = new ArrayList<>();
  private final List<BigInteger> mCatalan = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param mode the pattern class
   */
  protected InversionSequenceFirstMaximum(final Mode mode) {
    mMode = mode;
    mHeads.add(new Polynomial(new BigInteger[0]));
    mTransfers.add(null);
    mChoose.add(new BigInteger[] {BigInteger.ONE});
  }

  private BigInteger binomial(final int n, final int k) {
    if (k < 0 || k > n) {
      return BigInteger.ZERO;
    }
    while (mChoose.size() <= n) {
      final BigInteger[] prev = mChoose.get(mChoose.size() - 1);
      final BigInteger[] row = new BigInteger[prev.length + 1];
      row[0] = BigInteger.ONE;
      row[prev.length] = BigInteger.ONE;
      for (int j = 1; j < prev.length; ++j) {
        row[j] = prev[j - 1].add(prev[j]);
      }
      mChoose.add(row);
    }
    return mChoose.get(n)[k];
  }

  private static List<BigInteger> row(final List<List<BigInteger>> table, final int n) {
    while (table.size() <= n) {
      table.add(new ArrayList<>());
    }
    return table.get(n);
  }

  private BigInteger catalan(final int n) {
    while (mCatalan.size() <= n) {
      mCatalan.add(Functions.CATALAN.z(mCatalan.size()).bigIntegerValue());
    }
    return mCatalan.get(n);
  }

  // Testart, Lemmas 39 and 42: only the least letter can be repeated.
  private BigInteger singleRepeat(final int n, final int k) {
    if (n == 0 || k == 1) {
      return BigInteger.ONE;
    }
    final List<BigInteger> values = row(mSingleRepeat, n);
    while (values.size() < k - 1) {
      final int j = values.size() + 2;
      values.add(singleRepeat(n, j - 1).shiftLeft(1)
        .add(singleRepeat(n - 1, j)).subtract(singleRepeat(n - 1, j - 1))
        .subtract(binomial(j - 2, n).multiply(catalan(n))));
    }
    return values.get(k - 2);
  }

  // Testart, Lemma 47: the new words of length n using every letter.
  private BigInteger onto(final int n, final int d) {
    final List<BigInteger> values = row(mOnto, n);
    while (values.size() < d) {
      final int k = values.size() + 1;
      values.add(binomial(n - 1, k - 1).multiply(binomial(n + k, k - 1)).divide(BigInteger.valueOf(k)));
    }
    return values.get(d - 1);
  }

  private BigInteger tail(final int n, final int k) {
    if (n == 0) {
      return BigInteger.ONE;
    }
    switch (mMode) {
      case P110:
        BigInteger count = mTails.get(n - 1).get(k - 1);
        for (int d = 1; d <= Math.min(k, n); ++d) {
          count = count.add(binomial(k, d).multiply(onto(n, d)));
        }
        return count;
      default:
        // Mansour and Shattuck, Lemma 4.1 (120-avoiding words).
        BigInteger sum = BigInteger.ZERO;
        for (int t = (n + 1) / 2; t <= n; ++t) {
          final BigInteger term = binomial(t + k, k).multiply(binomial(t, n - t))
            .multiply(catalan(t));
          sum = ((n - t) & 1) == 0 ? sum.add(term) : sum.subtract(term);
        }
        return sum;
    }
  }

  // Low degree first. With sufficient spacing a single multiplication yields
  // the convolution without carries between adjacent coefficients.
  private static final class Polynomial {
    private final byte[][] mCoeffs;
    private final int mBits;

    private Polynomial(final BigInteger[] coeffs) {
      mCoeffs = new byte[coeffs.length][];
      int bits = 0;
      for (int j = 0; j < coeffs.length; ++j) {
        if (coeffs[j].signum() != 0) {
          mCoeffs[j] = coeffs[j].toByteArray();
          bits = Math.max(bits, coeffs[j].bitLength());
        }
      }
      mBits = bits;
    }

    private BigInteger pack(final int bytes) {
      final byte[] out = new byte[bytes * mCoeffs.length];
      for (int j = 0; j < mCoeffs.length; ++j) {
        final byte[] c = mCoeffs[j];
        if (c != null) {
          final int len = Math.min(bytes, c.length); // At most a leading sign byte is omitted.
          System.arraycopy(c, c.length - len, out, (mCoeffs.length - j) * bytes - len, len);
        }
      }
      return new BigInteger(1, out);
    }
  }

  private static void convolve(final BigInteger[] out, final Polynomial left, final Polynomial right) {
    if (left.mBits == 0 || right.mBits == 0) {
      return;
    }
    final int size = left.mCoeffs.length;
    final int bytes = (left.mBits + right.mBits + 32 - Integer.numberOfLeadingZeros(size - 1) + 7) / 8;
    final byte[] product = left.pack(bytes).multiply(right.pack(bytes)).toByteArray();
    for (int j = 0; j < size; ++j) {
      final int end = product.length - bytes * j;
      if (end <= 0) {
        break;
      }
      final int start = Math.max(0, end - bytes);
      out[j + 1] = out[j + 1].add(new BigInteger(1, product, start, end - start));
    }
  }

  // For a fixed head and successively larger suffixes, Pascal's identity
  // updates its convolution with binomial(k-1,r) or binomial(k+r+1,r).
  private final class HeadTransfer {
    private final BigInteger[] mHead;
    private final BigInteger[] mSums;
    private final BigInteger[] mWeighted;
    private final BigInteger[] mBinomial;
    private final BigInteger[] mRepeated;

    private HeadTransfer(final BigInteger[] head) {
      mHead = head;
      mSums = new BigInteger[head.length + 1];
      mWeighted = mMode == Mode.P201 ? new BigInteger[head.length + 1] : null;
      mSums[0] = BigInteger.ZERO;
      for (int m = 1; m <= head.length; ++m) {
        mSums[m] = mSums[m - 1].add(head[m - 1]);
      }
      if (mWeighted != null) {
        mWeighted[0] = BigInteger.ZERO;
        for (int m = 1; m <= head.length; ++m) {
          mWeighted[m] = mWeighted[m - 1].add(mSums[m]);
        }
      }
      mBinomial = mSums.clone();
      if (mMode == Mode.P011) {
        for (int m = 1; m <= head.length; ++m) {
          mBinomial[m] = mBinomial[m].subtract(BigInteger.ONE);
        }
      }
      mRepeated = mMode == Mode.P100 ? mSums.clone() : null;
    }

    private void add(final BigInteger[] out, final int suffix) {
      if (suffix == 0) {
        for (int m = 1; m <= mHead.length; ++m) {
          out[m] = out[m].add(mSums[m]);
        }
        return;
      }
      if (mMode == Mode.P201) {
        // Testart, Lemma 45: the rest of the suffix count is affine in k.
        final BigInteger alpha = BigInteger.ONE.shiftLeft(suffix)
          .subtract(BigInteger.valueOf(1 + (long) suffix * (suffix + 1) / 2));
        final BigInteger r = BigInteger.valueOf(suffix);
        final BigInteger size = BigInteger.valueOf((long) suffix + 1);
        for (int m = 1; m <= mHead.length; ++m) {
          mBinomial[m] = mBinomial[m - 1].add(mBinomial[m]).add(size.multiply(mHead[m - 1]));
          out[m] = out[m].add(mBinomial[m]).add(alpha.multiply(mWeighted[m])).subtract(r.multiply(mSums[m]));
        }
        return;
      }
      final BigInteger cat = catalan(suffix);
      BigInteger oldBinomial = BigInteger.ZERO;
      BigInteger oldRepeated = BigInteger.ZERO;
      for (int m = 1; m <= mHead.length; ++m) {
        final BigInteger previous = mBinomial[m];
        mBinomial[m] = mBinomial[m - 1].add(oldBinomial);
        oldBinomial = previous;
        final BigInteger distinct = cat.multiply(mBinomial[m]);
        if (mMode == Mode.P011) {
          // An all-zero head allows repetitions of zero in the suffix.
          out[m] = out[m].add(distinct).add(singleRepeat(suffix, m));
        } else {
          // Convolve the same single-repeat recurrence with the head.
          final BigInteger prev = mRepeated[m];
          mRepeated[m] = mRepeated[m - 1].shiftLeft(1).add(prev).subtract(oldRepeated)
            .add(mHead[m - 1]).subtract(distinct);
          oldRepeated = prev;
          out[m] = out[m].add(mRepeated[m]);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final BigInteger[] counts = new BigInteger[mN];
    Arrays.fill(counts, BigInteger.ZERO);
    counts[0] = BigInteger.ONE;
    if (mMode == Mode.P120 || mMode == Mode.P110) {
      for (int len = mN - 1; len >= 1; --len) {
        final int suffix = mN - len - 1;
        final List<BigInteger> tails = row(mTails, suffix);
        tails.add(tail(suffix, len));
        convolve(counts, mHeads.get(len), new Polynomial(tails.toArray(new BigInteger[0])));
      }
      mHeads.add(new Polynomial(counts));
    } else {
      for (int len = mN - 1; len >= 1; --len) {
        mTransfers.get(len).add(counts, mN - len - 1);
      }
      mTransfers.add(new HeadTransfer(counts));
    }
    BigInteger sum = BigInteger.ZERO;
    for (final BigInteger count : counts) {
      sum = sum.add(count);
    }
    return Z.valueOf(sum);
  }
}
