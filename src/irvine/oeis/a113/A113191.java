package irvine.oeis.a113;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A113191 Difference of two Lucas numbers.
 * @author Gregory Morse
 */
public class A113191 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mN = 0;

  @Override
  public Z next() {
    // For n >= 3, the least positive difference in the next row is L(n-1).
    while (mN < 3 || mPending.isEmpty() || mPending.first().compareTo(Functions.LUCAS.z(mN - 1)) >= 0) {
      final Z l = Functions.LUCAS.z(++mN);
      for (int k = 0; k <= mN; ++k) {
        final Z d = l.subtract(Functions.LUCAS.z(k));
        if (d.signum() > 0 || mN == 1 && d.isZero()) {
          mPending.add(d);
        }
      }
    }
    return mPending.pollFirst();
  }
}
