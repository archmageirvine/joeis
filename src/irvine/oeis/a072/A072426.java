package irvine.oeis.a072;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A072426 Numbers whose Hebrew name begin with the letter "Shin".
 * @author Gregory Morse
 */
public class A072426 extends Sequence1 {

  private final boolean mShin;
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param shin select Shin rather than Aleph
   */
  protected A072426(final boolean shin) {
    mShin = shin;
  }

  /** Construct the sequence. */
  public A072426() {
    this(true);
  }

  private boolean matches(final long value) {
    // Elef and alpayim both begin with Aleph. A lone million starts with Mem.
    long n = value;
    while (n >= 1000) {
      n /= 1000;
    }
    if (value >= 1000 && value < 3000) {
      return !mShin;
    }
    if (value >= 1000000 && n == 1) {
      return false;
    }
    if (n >= 100) {
      if (n < 300) {
        return false; // me'a, matayim
      }
      n /= 100;
    } else if (n >= 20) {
      if (n < 30) {
        return false; // esrim
      }
      n /= 10;
    } else if (n == 10) {
      return false;
    } else {
      n %= 10;
    }
    return mShin ? n == 2 || n == 3 || n >= 6 && n <= 8 : n == 0 || n == 1 || n == 4;
  }

  @Override
  public Z next() {
    do {
      mN = Math.incrementExact(mN);
    } while (!matches(mN));
    return Z.valueOf(mN);
  }
}
