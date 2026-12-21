package irvine.oeis.a403;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403526 Number of faces on the smallest fair die whose roll has the distribution of the number of black balls after n draws from an urn that starts with one black ball and replaces each ball drawn by two of the opposite color.
 * @author Sean A. Irvine
 */
public class A403526 extends Sequence1 {

  // After Alper Ferudun

  private int mN = 0;
  private final Map<Integer, Z> mRow = new HashMap<>();

  /** Construct the sequence. */
  public A403526() {
    mRow.put(1, Z.ONE);
  }

  @Override
  public Z next() {
    ++mN;
    final Map<Integer, Z> counts = new HashMap<>();
    for (final Map.Entry<Integer, Z> e : mRow.entrySet()) {
      final int b = e.getKey();
      final Z h = e.getValue();
      if (b > 0) {
        counts.merge(b - 1, h.multiply(b), Z::add);
      }
      if (mN > b) {
        counts.merge(b + 2, h.multiply(mN - b), Z::add);
      }
    }

    mRow.clear();
    mRow.putAll(counts);
    Z sum = Z.ZERO;
    Z gcd = Z.ZERO;
    for (final Z v : mRow.values()) {
      sum = sum.add(v);
      gcd = gcd.gcd(v);
    }
    return sum.divide(gcd);
  }
}
