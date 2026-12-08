package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A373781 List of indices of numbers k such that A373390(k) and A373390(k+2) are coprime.
 * @author Gregory Morse
 */
public class A373781 extends Sequence1 {

  private final A373390 mA = new A373390();
  private final boolean mCoprime;
  private Z mFirst = mA.next();
  private Z mSecond = mA.next();
  private long mIndex = 0;

  /** Construct the sequence. */
  public A373781() {
    this(true);
  }

  /**
   * Select the coprime or noncoprime pairs.
   * @param coprime true to select coprime pairs
   */
  protected A373781(final boolean coprime) {
    mCoprime = coprime;
  }

  @Override
  public Z next() {
    while (true) {
      final Z first = mFirst;
      mFirst = mSecond;
      mSecond = mA.next();
      ++mIndex;
      if (first.gcd(mSecond).isOne() == mCoprime) {
        return Z.valueOf(mIndex);
      }
    }
  }
}
