package irvine.oeis.a344;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A344604 Number of alternating compositions of n, including twins (x,x).
 * @author Gregory Morse
 */
public class A344604 extends Sequence0 {

  // Prefix and suffix sums by final part, with the singleton in both directions.
  private final List<Z[]> mDown = new ArrayList<>();
  private final List<Z[]> mUp = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mUp.size();
    final Z[] down = new Z[n + 1];
    final Z[] up = new Z[n + 2];
    down[0] = Z.ZERO;
    up[n + 1] = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final int r = n - k;
      up[k] = r == 0 ? Z.ONE : mDown.get(r)[Math.min(k - 1, r)];
      down[k] = down[k - 1].add(r == 0 ? Z.ONE : k < r ? mUp.get(r)[k + 1] : Z.ZERO);
    }
    for (int k = n; k >= 1; --k) {
      up[k] = up[k].add(up[k + 1]);
    }
    mDown.add(down);
    mUp.add(up);
    // For even n the twin replaces the double-counted singleton.
    return n == 0 ? Z.ONE : up[1].add(down[n]).subtract(n & 1);
  }
}
