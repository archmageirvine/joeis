package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a094.A094665;
import irvine.oeis.a156.A156919;
import irvine.oeis.triangle.Triangle;

/**
 * A162005 The EG1 triangle.
 * @author Gregory Morse
 */
public class A162005 extends Triangle {

  private final A094665 mRows = new A094665();
  private final A156919 mT = new A156919();
  private Z[] mCoeffs;

  /** Construct the sequence. */
  public A162005() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      mCoeffs = new Z[n + 1];
      for (int j = 0; j <= n; ++j) {
        mCoeffs[j] = mRows.next().shiftLeft(n - j);
        mT.next();
      }
    }
    Z sum = Z.ZERO;
    for (int i = 0; i <= k; ++i) {
      for (int j = i; j <= n - k + i; ++j) {
        final Z term = mCoeffs[j].multiply(mT.get(j, i)).multiply(Functions.BINOMIAL.z(n - j, k - i));
        sum = ((k - i) & 1) == 0 ? sum.add(term) : sum.subtract(term);
      }
    }
    return sum.abs();
  }
}
