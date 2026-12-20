package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A055978 A sequence related to Ramanujan's tau function.
 * @author Sean A. Irvine
 */
public class A055978 extends AbstractSequence {

  /** Construct the sequence. */
  public A055978() {
    super(4);
  }

  // After Michael Somos
  private final EtaProductSequence mEta = new EtaProductSequence(0, "[1,2;2,-1;4,18]");
  private final ArrayList<Z> mCoefficients = new ArrayList<>();

  @Override
  public Z next() {
    mCoefficients.add(mEta.next());
    final int n = mCoefficients.size();
    Z sum = Z.ZERO;
    for (long k = 1; k * k <= n; ++k) {
      sum = sum.add(mCoefficients.get((int) (n - k * k)).multiply(k * k));
    }
    return sum;
  }
}
