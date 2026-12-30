package irvine.oeis.a102;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.Sequence1;

/**
 * A102659 List of Lyndon words on {1,2} sorted first by length and then lexicographically.
 * @author Gregory Morse
 */
public class A102659 extends Sequence1 {

  private final int mAlphabet;
  private final boolean mDual;
  private int[] mWord = new int[0];

  /**
   * Construct the sequence.
   * @param alphabet size of the digit alphabet starting at 1
   * @param dual reverse the alphabet order for factorization
   */
  protected A102659(final int alphabet, final boolean dual) {
    mAlphabet = alphabet;
    mDual = dual;
  }

  /** Construct the sequence. */
  public A102659() {
    this(2, false);
  }

  private void advance() {
    int k = mWord.length;
    while (--k >= 0) {
      if (++mWord[k] <= mAlphabet) {
        return;
      }
      mWord[k] = 1;
    }
    mWord = new int[mWord.length + 1];
    Arrays.fill(mWord, 1);
  }

  @Override
  public Z next() {
    do {
      advance();
    } while (CompositionLyndonCounts.length(mWord, mDual) != 1);
    Z res = Z.ZERO;
    for (final int digit : mWord) {
      res = res.multiply(10).add(digit);
    }
    return res;
  }
}
