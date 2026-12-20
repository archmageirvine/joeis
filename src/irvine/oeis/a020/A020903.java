package irvine.oeis.a020;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A020903 Lim f(f(...f(n))) where f is the fractal sequence given by f(n)=A002260(n+1).
 * @author Sean A. Irvine
 */
public class A020903 extends CachedSequence {

  // After Robert Israel

  /** Construct the sequence. */
  public A020903() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.valueOf(n);
    }
    final long t = (Functions.SQRT.l(8L * n + 1) - 1) / 2;
    return a((int) (n + 1 - t * (t + 1) / 2));
  }
}
