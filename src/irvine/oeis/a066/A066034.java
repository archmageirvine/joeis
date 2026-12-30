package irvine.oeis.a066;

import irvine.math.cr.CR;
import irvine.math.cr.StieltjesGamma;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A066034 Second term in the continued fraction expansion of StieltjesGamma[n].
 * @author Gregory Morse
 */
public class A066034 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final CR gamma = new StieltjesGamma(++mN);
    final CR x = gamma.abs();
    return x.subtract(x.floor()).inverse().floor().multiply(gamma.signum());
  }
}
