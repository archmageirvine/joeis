package irvine.oeis.a009;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A009571 Least m such that if a/b &lt; c/d are Farey fractions of order n then there exists k such that a/b &lt; k/m &lt; c/d, k/m reduced.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A009571 extends Sequence1 {

  private long mOrder = 0;
  private Z mDenominator = Z.TWO;

  private boolean fits() {
    long a = 0;
    long b = 1;
    long c = 1;
    long d = mOrder;
    while (true) {
      // Check the open interval between consecutive Farey fractions.
      final Z last = mDenominator.multiply(c).subtract(1).divide(d);
      Z k = mDenominator.multiply(a).divide(b).add(1);
      while (k.compareTo(last) <= 0 && !Functions.GCD.z(k, mDenominator).isOne()) {
        k = k.add(1);
      }
      if (k.compareTo(last) > 0) {
        return false;
      }
      if (c == d) {
        return true;
      }
      final long f = (mOrder + b) / d;
      final long nextNumerator = f * c - a;
      final long nextDenominator = f * d - b;
      a = c;
      b = d;
      c = nextNumerator;
      d = nextDenominator;
    }
  }

  @Override
  public Z next() {
    ++mOrder;
    // The finer Farey partition cannot make a smaller denominator work.
    while (!fits()) {
      mDenominator = mDenominator.add(1);
    }
    return mDenominator;
  }
}
