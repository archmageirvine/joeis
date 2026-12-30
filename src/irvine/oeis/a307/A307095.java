package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000002;

/**
 * A307095 Let K_n = prefix of length n of Kolakoski sequence A000002; a(n) is the length of the longest palindromic suffix of K_n.
 * @author Gregory Morse
 */
public class A307095 extends Sequence1 {

  private final Sequence mSource;
  private final boolean mUnique;
  private final StringBuilder mWord = new StringBuilder();
  private int mLength = 0;

  /**
   * Construct the sequence.
   * @param source single-digit symbols
   * @param unique return zero if the longest palindromic suffix occurs earlier
   */
  protected A307095(final Sequence source, final boolean unique) {
    mSource = source;
    mUnique = unique;
  }

  /** Construct the sequence. */
  public A307095() {
    this(new A000002(), false);
  }

  private boolean isPalindrome(final int start) {
    for (int i = start, j = mWord.length() - 1; i < j; ++i, --j) {
      if (mWord.charAt(i) != mWord.charAt(j)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    mWord.append(mSource.next());
    final int n = mWord.length();
    // Removing both endpoints leaves a palindromic suffix of the previous word.
    mLength = Math.min(n, mLength + 2);
    while (!isPalindrome(n - mLength)) {
      --mLength;
    }
    return mUnique && mWord.indexOf(mWord.substring(n - mLength)) < n - mLength ? Z.ZERO : Z.valueOf(mLength);
  }
}
