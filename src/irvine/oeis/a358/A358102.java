package irvine.oeis.a358;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A358102 Numbers of the form prime(w)*prime(x)*prime(y) with w &gt;= x &gt;= y such that 2w = 3x + 4y.
 * @author Gregory Morse
 */
public class A358102 extends Sequence1 {

  private final TreeMap<Z, int[]> mQueue = new TreeMap<>();
  private int mX;

  private void insert(final int x, final int y) {
    final Z product = Functions.PRIME.z(x).multiply(Functions.PRIME.z(y)).multiply(Functions.PRIME.z(3L * (x / 2) + 2L * y));
    mQueue.put(product, new int[] {x, y});
  }

  @Override
  public Z next() {
    // x is even. Each row for fixed x increases with y, as do the row minima.
    if (mQueue.isEmpty()) {
      mX += 2;
      insert(mX, 1);
    }
    final Map.Entry<Z, int[]> e = mQueue.pollFirstEntry();
    final int x = e.getValue()[0];
    final int y = e.getValue()[1];
    if (y < x) {
      insert(x, y + 1);
    }
    if (y == 1) {
      mX += 2;
      insert(mX, 1);
    }
    return e.getKey();
  }
}
