package irvine.oeis.a049;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A049075 Eigensequence of a power series transformation.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A049075 extends CachedSequence {

  private final EulerTransform mEuler = new EulerTransform() {
    @Override
    protected Z advance() {
      final Z term = A049075.this.a(mN);
      return (mN & 3) == 0 ? term.subtract(A049075.this.a(mN / 2)) : term;
    }
  };

  /** Construct the sequence. */
  public A049075() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int k = values().size() + 1; k < n; ++k) {
      a(k);
    }
    return n == 1 ? Z.ONE : mEuler.next();
  }
}
