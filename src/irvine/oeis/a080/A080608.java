package irvine.oeis.a080;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A080608 Deletable primes: primes such that removing some digit leaves either the empty string or another deletable prime (possibly preceded by some zeros).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A080608 extends A000040 {

  private final HashSet<Z> mDeleteable = new HashSet<>();
  private final int mBase;
  private final Z mRadix;
  private final boolean mLeadingZeros;
  private final boolean mDeletable;

  /** Construct the sequence. */
  public A080608() {
    this(10, true, true);
  }

  /**
   * Enumerate primes according to their deletability in the specified base.
   * @param base digit base (in base two the primes 2 and 3 are the seeds)
   * @param leadingZeros permit a deletion that exposes leading zeros
   * @param deletable select deletable rather than nondeletable primes
   */
  protected A080608(final int base, final boolean leadingZeros, final boolean deletable) {
    mBase = base;
    mRadix = Z.valueOf(base);
    mLeadingZeros = leadingZeros;
    mDeletable = deletable;
  }

  private boolean is(final Z p) {
    if (p.compareTo(mRadix) < 0 || (mBase == 2 && p.compareTo(Z.THREE) <= 0)) {
      return true;
    }
    final String s = p.toString(mBase);
    for (int k = 0; k < s.length(); ++k) {
      if (k == 0 && !mLeadingZeros && s.charAt(1) == '0') {
        continue;
      }
      final Z q = new Z(s.substring(0, k) + s.substring(k + 1), mBase);
      if (mDeleteable.contains(q)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final boolean deletable = is(p);
      if (deletable) {
        mDeleteable.add(p);
      }
      if (deletable == mDeletable) {
        return p;
      }
    }
  }
}
