package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400015 The smallest term from palindrome chains of length 3 in base 4.
 * @author Sean A. Irvine
 */
public class A400015 extends Sequence1 {

  private int mK = 4;
  private int[] mDigits;
  private Z mN;
  private Z mRevN;
  private Z[] mNWeights;
  private Z[] mRevWeights;

  /** Construct the sequence. */
  public A400015() {
    mN = Z.FOUR.pow(mK - 1).add(10);
    mRevN = Z.TEN.multiply(Z.valueOf(4).pow(mK - 2)).add(1);
    final int len = mK - 4;
    mDigits = new int[len];
    mNWeights = new Z[len];
    mRevWeights = new Z[len];
    Z p = Z.valueOf(16);
    for (int i = 0; i < len; ++i) {
      mNWeights[i] = p;
      p = p.multiply(4);
    }
    p = Z.FOUR.pow(mK - 3);
    for (int i = 0; i < len; ++i) {
      mRevWeights[i] = p;
      p = p.divide(4);
    }
  }

  /**
   * Advance the base-4 counter and update both numbers.
   */
  private void advance() {
    for (int i = 0; i < mDigits.length; ++i) {
      if (mDigits[i] < 3) {
        ++mDigits[i];
        mN = mN.add(mNWeights[i]);
        mRevN = mRevN.add(mRevWeights[i]);
        return;
      }
      mDigits[i] = 0;
      mN = mN.subtract(mNWeights[i].multiply(3));
      mRevN = mRevN.subtract(mRevWeights[i].multiply(3));
    }
    // All combinations exhausted: move to the next K.
    ++mK;
    mN = Z.FOUR.pow(mK - 1).add(10);
    mRevN = Z.TEN.multiply(Z.FOUR.pow(mK - 2)).add(1);
    final int len = mK - 4;
    mDigits = new int[len];
    mNWeights = new Z[len];
    mRevWeights = new Z[len];
    Z p = Z.valueOf(16);
    for (int i = 0; i < len; ++i) {
      mNWeights[i] = p;
      p = p.multiply(4);
    }
    p = Z.valueOf(4).pow(mK - 3);
    for (int i = 0; i < len; ++i) {
      mRevWeights[i] = p;
      p = p.divide(4);
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (mN.multiply(5).equals(mRevN.multiply(2))) {
        final Z result = mN;
        advance();
        return result;
      }
      advance();
    }
  }
}
