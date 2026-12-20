package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A163491 A fractal sequence (if we delete the first occurrence of n we get the sequence itself).
 * @author Georg Fischer
 */
public class A163491 extends CachedSequence {

  // a(n) = (n+2)/3 if n == 1 (mod 3), otherwise a(n) = a(floor(n*2/3)).

  /** Construct the sequence. */
  public A163491() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return n % 3 == 1 ? Z.valueOf((n + 2) / 3) : a((n * 2L) / 3);
  }
}
