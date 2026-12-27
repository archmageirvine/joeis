package irvine.oeis.a084;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A084822 Signature sequence of x, where x=0.577284608955710564894... (A084823) is the unique number between 0 and 1 having the property that the signature sequence of x is equal to the continued fraction expansion of x.
 * @author Gregory Morse
 */
public class A084822 extends Sequence1 {

  private final List<Integer> mColumns = new ArrayList<>();
  private Z mP0 = Z.ONE;
  private Z mQ0 = Z.ZERO;
  private Z mP = Z.ZERO;
  private Z mQ = Z.ONE;

  @Override
  public Z next() {
    // After n terms the endpoints of the continued fraction interval are
    // Farey neighbors. Their mediant endpoint has denominator > n, so it
    // orders i+j*x exactly: two candidate j values differ by at most n.
    final Z p = mP.add(mP0);
    final Z q = mQ.add(mQ0);
    int best = 0;
    Z min = null;
    for (int i = 0; i <= mColumns.size(); ++i) {
      final int j = i == mColumns.size() ? 0 : mColumns.get(i);
      final Z score = q.multiply(i).add(p.multiply(j));
      if (min == null || score.compareTo(min) < 0) {
        best = i;
        min = score;
      }
    }
    if (best == mColumns.size()) {
      mColumns.add(1);
    } else {
      mColumns.set(best, mColumns.get(best) + 1);
    }
    final Z a = Z.valueOf(best + 1);
    final Z h = mP.multiply(a).add(mP0);
    final Z k = mQ.multiply(a).add(mQ0);
    mP0 = mP;
    mQ0 = mQ;
    mP = h;
    mQ = k;
    return a;
  }
}
