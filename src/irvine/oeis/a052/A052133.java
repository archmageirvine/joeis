package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a002.A002487;

/**
 * A052133 CONTINUANT transform of 0, 1, 1, 2, 1, 3, 2, 3, ... (A002487).
 * @author Sean A. Irvine
 */
public class A052133 extends CachedSequence {

  private final A002487 mB = new A002487();

  /** Construct the sequence. */
  public A052133() {
    super(0);
  }

  @Override
  protected Z compute(final Z n) {
    if (n.signum() <= 0) {
      return Z.ZERO;
    }
    return n.equals(Z.ONE) ? Z.ONE : mB.a(n).multiply(a(n.subtract(1))).add(a(n.subtract(2)));
  }
}
