package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A087870 Primes of the form (4n+1)^2 + (4m+2)^2 where n=1,2,3.., m=1,2,3..
 * @author Sean A. Irvine
 */
public class A087870 extends TwoParameterFormSequence {

  /** Construct the sequence. */
  public A087870() {
    super(1, 1, 1, (x, y) -> Z.valueOf(4 * x + 1).square().add(Z.valueOf(4 * y + 2).square()));
  }

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    return super.accept(x, y, n, prev) && n.isProbablePrime();
  }
}
