package irvine.oeis.a087;

import java.util.TreeSet;

import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000959;
import irvine.util.string.StringUtils;

/**
 * A087673 a(n) is smallest number m such that (m = product of n primes, not necessarily distinct ones) and all divisors of m are lucky numbers.
 * @author Sean A. Irvine
 */
public class A087673 extends Sequence1 {

  private final boolean mVerbose = "true".equals(System.getProperty("oeis.verbose"));
  private final Sequence mA = new A000959();
  private final TreeSet<Z> mLucky = new TreeSet<>();
  private Z mMin = null;
  private Z mLimit = Z.valueOf(100);
  private int mN = 0;
  {
    mLucky.add(mA.next());
  }

  private boolean isLucky(final Z n) {
    while (n.compareTo(mLucky.last()) > 0) {
      mLucky.add(mA.next());
    }
    return mLucky.contains(n);
  }

  private boolean isLucky(final FactorSequence fs) {
    for (final Z d : fs.divisors()) {
      if (!isLucky(d)) {
        return false;
      }
    }
    return true;
  }

  private void search(final FactorSequence fs, final Z prod, Z p) {
    //System.out.println(mN + " " + fs.bigOmega() + " " + prod + " " + FactorSequence.toString(fs));
    if (fs.bigOmega() == mN) {
      if (mMin == null || prod.compareTo(mMin) < 0) {
        mMin = prod;
        if (mVerbose) {
          StringUtils.message("n=" + mN + " new minimum=" + mMin);
        }
      }
      return;
    }
    while (true) {
      do {
        p = Functions.NEXT_PRIME.z(p);
      } while (!isLucky(p));
      Z t = prod.multiply(p);
      if (t.compareTo(mLimit) > 0 || (mMin != null && t.compareTo(mMin) > 0)) {
        return;
      }
      final FactorSequence fs1 = new FactorSequence(fs);
      fs1.add(p, FactorSequence.PRIME);
      while (true) {
        if (!isLucky(fs1)) {
          break;
        }
        search(fs1, t, p);
        t = t.multiply(p);
        if (t.compareTo(mLimit) > 0 || (mMin != null && t.compareTo(mMin) > 0)) {
          break;
        }
        fs1.add(p, FactorSequence.PRIME);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mMin = null;
    while (true) {
      search(new FactorSequence(), Z.ONE, Z.TWO);
      if (mMin != null) {
        return mMin;
      }
      mLimit = mLimit.multiply(10);
      if (mVerbose) {
        StringUtils.message("n=" + mN + " limit extended to " + mLimit);
      }
    }
  }
}
