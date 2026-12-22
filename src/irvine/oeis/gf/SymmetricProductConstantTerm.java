package irvine.oeis.gf;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Constant terms of products of powers of symmetric binomials or trinomials.
 * @author Gregory Morse
 */
public class SymmetricProductConstantTerm extends Sequence0 {

  private static final int MASK = (1 << Z.BASE_BITS) - 1;
  private final IntUnaryOperator mWeight;
  private final IntUnaryOperator mPower;
  private final boolean mMiddle;
  private int mN = -1;
  private int mDegree = 0;
  private int mWords = 1;
  private int[] mCoefficients = {1};
  private Z mMass = Z.ONE;

  /**
   * Construct the sequence for a product starting at k=1.
   * @param weight positive exponent w(k)
   * @param power power of each factor
   * @param middle include 1 in x^w + 1 + x^(-w)
   */
  protected SymmetricProductConstantTerm(final IntUnaryOperator weight, final int power, final boolean middle) {
    this(weight, k -> power, middle);
  }

  /**
   * Construct the sequence with a separate power for each factor.
   * @param weight positive exponent w(k)
   * @param power power of factor k
   * @param middle include 1 in x^w + 1 + x^(-w)
   */
  protected SymmetricProductConstantTerm(final IntUnaryOperator weight, final IntUnaryOperator power, final boolean middle) {
    mWeight = weight;
    mPower = power;
    mMiddle = middle;
  }

  /**
   * Construct the constant terms when every one of the first n factors has power n.
   * @param weight positive exponent w(k)
   * @param middle include 1 in x^w + 1 + x^(-w)
   */
  protected SymmetricProductConstantTerm(final IntUnaryOperator weight, final boolean middle) {
    this(weight, null, middle);
  }

  /**
   * Compute the constant term of a finite product.
   * @param factors number of factors
   * @param weight positive exponent w(k)
   * @param power power of factor k
   * @param middle include 1 in x^w + 1 + x^(-w)
   * @return the constant coefficient
   */
  public static Z constantTerm(final int factors, final IntUnaryOperator weight, final IntUnaryOperator power, final boolean middle) {
    final SymmetricProductConstantTerm product = new SymmetricProductConstantTerm(weight, power, middle);
    return product.skip(factors).next();
  }

  private int position(final int k) {
    // The shifted product is palindromic; store only its lower half.
    return k < 0 || k > mDegree ? -1 : Math.min(k, mDegree - k) * mWords;
  }

  private long word(final int pos, final int k) {
    return pos < 0 ? 0 : mCoefficients[pos + k];
  }

  private void multiply(final int w) {
    mMass = mMass.multiply(mMiddle ? 3 : 2);
    final int words = (mMass.bitLength() + Z.BASE_BITS - 1) / Z.BASE_BITS;
    final int degree = Math.addExact(mDegree, mMiddle ? Math.multiplyExact(2, w) : w);
    final int[] next = new int[Math.multiplyExact(degree / 2 + 1, words)];
    int to = 0;
    for (int k = 0; k <= degree / 2; ++k, to += words) {
      final int a = position(k);
      final int b = position(k - w);
      final int c = mMiddle ? position(k - 2 * w) : -1;
      long carry = 0;
      for (int i = 0; i < mWords; ++i) {
        final long sum = word(a, i) + word(b, i) + word(c, i) + carry;
        next[to + i] = (int) sum & MASK;
        carry = sum >>> Z.BASE_BITS;
      }
      if (words > mWords) {
        next[to + mWords] = (int) carry;
      }
    }
    mCoefficients = next;
    mDegree = degree;
    mWords = words;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int w = mWeight.applyAsInt(mN);
    if (mPower == null) {
      // Raising the powers of the old factors requires one extra copy of each.
      for (int k = 1; k < mN; ++k) {
        multiply(mWeight.applyAsInt(k));
      }
    }
    final int power = mPower == null ? mN : mPower.applyAsInt(mN);
    for (int k = 0; k < power; ++k) {
      multiply(w);
    }
    // With no middle term, x^w + x^(-w) = x^(-w) (1 + (x^2)^w).
    if ((mDegree & 1) != 0) {
      return Z.ZERO;
    }
    final int center = (mDegree / 2) * mWords;
    int len = mWords;
    while (len > 0 && mCoefficients[center + len - 1] == 0) {
      --len;
    }
    return len == 0 ? Z.ZERO : new Z(Arrays.copyOfRange(mCoefficients, center, center + len), len);
  }
}
