package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Ordered numbers with prescribed symmetry of their Fibonacci digit words.
 * @author Gregory Morse
 */
public class FibonacciSymmetricSequence extends Sequence1 {

  /** Word conditions. */
  protected enum Type { PALINDROME, REPEATED_HALF }

  private final boolean mDual;
  private final boolean mAlsoBinary;
  private final Type mType;
  private boolean mZeroPending;
  private int mLength = 0;
  private boolean[] mHalf = new boolean[0];
  private Z[] mWeights;
  private long[] mSmallWeights;
  private boolean mSmall;
  private Z mValue;
  private long mSmallValue;

  /**
   * Construct the sequence.
   * @param type required word symmetry
   * @param dual select the dual representation
   * @param alsoBinary also require an ordinary binary palindrome
   */
  protected FibonacciSymmetricSequence(final Type type, final boolean dual, final boolean alsoBinary) {
    mType = type;
    mDual = dual;
    mAlsoBinary = alsoBinary;
    mZeroPending = type == Type.PALINDROME;
  }

  private void set(final int j, final boolean occupied) {
    if (mHalf[j] != occupied) {
      mHalf[j] = occupied;
      if (mSmall) {
        mSmallValue += occupied ? mSmallWeights[j] : -mSmallWeights[j];
      } else {
        mValue = occupied ? mValue.add(mWeights[j]) : mValue.subtract(mWeights[j]);
      }
    }
  }

  private void fillTail(final int first) {
    final int last = mHalf.length - 1;
    for (int k = first; k <= last; ++k) {
      // The least continuation has zeros except for mandatory ones in the dual case.
      set(k, mDual && (!mHalf[k - 1] || k == last && (mLength & 1) == 0));
    }
  }

  private void beginLength() {
    final boolean repeat = mType == Type.REPEATED_HALF;
    mLength = repeat ? (mLength == 0 ? 4 : mLength + 2) : mLength + 1;
    if (mLength == 2 && !mDual) {
      ++mLength;
    }
    final int h = (mLength + 1) / 2;
    mHalf = new boolean[h];
    mWeights = new Z[h];
    Z total = Z.ZERO;
    for (int j = 0; j < h; ++j) {
      final int left = mLength + 1 - j;
      final int right = repeat ? h + 1 - j : j + 2;
      final Z weight = Functions.FIBONACCI.z(left);
      mWeights[j] = left == right ? weight : weight.add(Functions.FIBONACCI.z(right));
      total = total.add(mWeights[j]);
    }
    mSmall = total.bitLength() < Long.SIZE;
    mSmallValue = 0;
    mValue = Z.ZERO;
    if (mSmall) {
      mSmallWeights = new long[h];
      for (int j = 0; j < h; ++j) {
        mSmallWeights[j] = mWeights[j].longValueExact();
      }
    }
    set(0, true);
    fillTail(1);
  }

  private void advance() {
    for (int i = mHalf.length - 1; i > 0; --i) {
      final boolean restrictedEnd = i == mHalf.length - 1 && (mLength & 1) == 0;
      if (!mHalf[i] && (mDual || !restrictedEnd && !mHalf[i - 1])) {
        set(i, true);
        fillTail(i + 1);
        return;
      }
    }
    beginLength();
  }

  @Override
  public Z next() {
    if (mZeroPending) {
      mZeroPending = false;
      return Z.ZERO;
    }
    if (mLength == 0) {
      beginLength();
    }
    while (true) {
      if (mSmall) {
        final long value = mSmallValue;
        advance();
        if (!mAlsoBinary || Long.reverse(value) >>> Long.numberOfLeadingZeros(value) == value) {
          return Z.valueOf(value);
        }
      } else {
        final Z value = mValue;
        advance();
        if (!mAlsoBinary || value.equals(Functions.REVERSE.z(2, value))) {
          return value;
        }
      }
    }
  }
}
