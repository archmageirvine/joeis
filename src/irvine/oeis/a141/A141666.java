package irvine.oeis.a141;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a004.A004018;
import irvine.oeis.triangle.Triangle;

/**
 * A141666 A symmetrical triangle of coefficients based on A004018 (or number of ways of writing n as a sum of 2 squares): t(n,m) = r2(n-m+1)*r2(m+1).
 * @author Gregory Morse
 */
public class A141666 extends Triangle {

  private final A004018 mR2 = new A004018();
  private final List<Z> mCounts = new ArrayList<>();

  @Override
  protected Z compute(final int n, final int k) {
    while (mCounts.size() <= n) {
      mCounts.add(mR2.next());
    }
    return mCounts.get(k).multiply(mCounts.get(n - k));
  }
}
