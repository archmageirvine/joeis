package irvine.oeis.a100;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100982 Number of admissible sequences of order n; related to 3x+1 problem and Wagon's constant.
 * @author Sean A. Irvine
 */
public class A100982 extends Sequence1 {

  private final List<Z> mT = new ArrayList<>();
  private int mN = 0;
  private int mKm = 2;

  /** Construct the sequence. */
  public A100982() {
    mT.add(Z.ONE);
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    if (mN == 2) {
      return Z.ONE;
    }
    // Generate the next row
    final Z p3 = Z.THREE.pow(mN - 1);
    final Z p2 = Z.TWO.pow(mKm + 1);
    final int c = p3.compareTo(p2) < 0 ? 1 : 2;
    // Calculate suffix sums of the current row
    final int len = mT.size();
    final Z[] suffix = new Z[len + 1];
    suffix[len] = Z.ZERO;
    for (int i = len - 1; i >= 0; --i) {
      suffix[i] = suffix[i + 1].add(mT.get(i));
    }
    // Construct the next row
    final List<Z> t1 = new ArrayList<>();
    if (c == 2) {
      t1.add(suffix[0]);
    }
    for (int i = 0; i < len; ++i) {
      t1.add(suffix[i]);
    }
    mKm += c;
    mT.clear();
    mT.addAll(t1);
    // Return the sum of the new row.
    Z sum = Z.ZERO;
    for (final Z v : mT) {
      sum = sum.add(v);
    }
    return sum;
  }
}
