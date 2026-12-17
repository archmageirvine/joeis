package irvine.oeis.a066;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A066301 a(n) = 0 if n is squarefree, otherwise 1 + a(n/rad(n)) where rad = A007947 (squarefree kernel).
 * @author Sean A. Irvine
 */
public class A066301 extends CachedSequence {

  /** Construct the sequence. */
  public A066301() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final FactorSequence fs = Jaguar.factor(n);
    if (fs.isSquareFree()) {
      return Z.ZERO;
    }
    return a(n / fs.squareFreeKernel().intValueExact()).add(1);
  }
}
