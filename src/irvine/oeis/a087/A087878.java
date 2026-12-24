package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A087878 Primes of the form (4n+3)^2 + (4m)^2, m,n = 0, 1, 2, ...
 * @author Sean A. Irvine
 */
public class A087878 extends TwoParameterFormSequence {

  /** Construct the sequence. */
  public A087878() {
    super(1, 0, 0, (x, y) -> Z.valueOf(4 * x + 3).square().add(Z.valueOf(4 * y).square()));
  }

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    return super.accept(x, y, n, prev) && n.isProbablePrime();
  }
}
