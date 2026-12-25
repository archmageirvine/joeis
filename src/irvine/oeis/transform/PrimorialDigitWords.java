package irvine.oeis.transform;

import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Enumerate allowed primorial digit words in increasing numeric order.
 * @author Gregory Morse
 */
public class PrimorialDigitWords extends AbstractSequence {
  private final IntBinaryOperator mLimit;
  private final IntPredicate mAccept;
  private final boolean mPalindrome;
  private final boolean mPermutation;
  private boolean mZero;
  private int[] mDigits = new int[0];
  private int mPosition = -1;

  /**
   * Construct the digit enumeration.
   * @param offset first sequence index
   * @param includeZero whether to emit zero
   * @param palindrome whether to mirror each prefix
   * @param limit function of the position from the right and its maximum allowed digit
   * @param accept additional digit predicate
   */
  public PrimorialDigitWords(final int offset, final boolean includeZero, final boolean palindrome,
                            final IntBinaryOperator limit, final IntPredicate accept) {
    this(offset, includeZero, palindrome, false, limit, accept);
  }

  /**
   * Construct the digit enumeration, optionally using every digit of 0..length-1 once.
   * @param offset first sequence index
   * @param includeZero whether to emit zero
   * @param palindrome whether to mirror each prefix
   * @param permutation whether every digit must occur exactly once
   * @param limit function of the position from the right and its maximum allowed digit
   * @param accept additional digit predicate
   */
  public PrimorialDigitWords(final int offset, final boolean includeZero, final boolean palindrome, final boolean permutation,
                            final IntBinaryOperator limit, final IntPredicate accept) {
    super(offset);
    mZero = includeZero;
    mPalindrome = palindrome;
    mPermutation = permutation;
    mLimit = limit;
    mAccept = accept;
  }

  private boolean allowed() {
    final int d = mDigits[mPosition];
    if (!mAccept.test(d)) {
      return false;
    }
    if (mPermutation) {
      if (d >= mDigits.length) {
        return false;
      }
      for (int k = 0; k < mPosition; ++k) {
        if (mDigits[k] == d) {
          return false;
        }
      }
    }
    return true;
  }

  private Z word() {
    Z out = Z.ZERO;
    for (int j = 0; j < mDigits.length; ++j) {
      final int k = mPalindrome ? Math.min(j, mDigits.length - 1 - j) : j;
      out = out.multiply(Functions.PRIME.z(mDigits.length - j)).add(mDigits[k]);
    }
    return out;
  }

  @Override
  public Z next() {
    if (mZero) {
      mZero = false;
      return Z.ZERO;
    }
    while (true) {
      if (mPosition < 0) {
        mDigits = new int[mDigits.length + 1];
        mPosition = 0;
      }
      final int i = mPalindrome ? mPosition + 1 : mDigits.length - mPosition;
      final int max = mLimit.applyAsInt(i, Functions.PRIME.i(i) - 1);
      if (++mDigits[mPosition] > max) {
        --mPosition;
      } else if (allowed()) {
        if (mPosition + 1 == (mPalindrome ? (mDigits.length + 1) / 2 : mDigits.length)) {
          return word();
        }
        mDigits[++mPosition] = -1;
      }
    }
  }
}
