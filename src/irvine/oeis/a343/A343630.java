package irvine.oeis.a343;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A343630 Coordinate triples (x(n), y(n), z(n); n &gt;= 0) of the 3D spiral filling space with shells of increasing radius, using circles at fixed z-values which alternatingly move up and down as do the x-values.
 * @author Gregory Morse
 */
public class A343630 extends Sequence0 {

  private final Deque<Z> mTerms = new ArrayDeque<>();
  private long mShell = -1;
  private int mDirection = 1;

  protected void add(final long x, final long y, final long z) {
    mTerms.add(Z.valueOf(x));
    mTerms.add(Z.valueOf(y));
    mTerms.add(Z.valueOf(z));
  }

  protected void shell(final long n, final int direction) {
    final long r = Functions.SQRT.l(n);
    for (long h = -r; h <= r; ++h) {
      final long t = n - h * h;
      if (t == 0) {
        add(0, 0, direction * h);
      } else {
        // A quadrant includes its initial axis but not its final axis.
        for (int q = 0; q < 4; ++q) {
          for (long x = Functions.SQRT.l(t); x > 0; --x) {
            final long s = t - x * x;
            final long y = Functions.SQRT.l(s);
            if (y * y == s) {
              add(q == 0 ? x : q == 1 ? -y : q == 2 ? -x : y,
                q == 0 ? y : q == 1 ? x : q == 2 ? -y : -x, direction * h);
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mTerms.isEmpty()) {
      // Only a nonempty shell reverses the scan.
      do {
        shell(++mShell, mDirection);
      } while (mTerms.isEmpty());
      mDirection = -mDirection;
    }
    return mTerms.remove();
  }
}
