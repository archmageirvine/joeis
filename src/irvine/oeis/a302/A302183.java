package irvine.oeis.a302;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001006;

/**
 * A302183 Number of 3D n-step walks of type abd.
 * @author Gregory Morse
 */
public class A302183 extends Sequence0 {

  private final A001006 mMotzkin = new A001006();
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    return Integers.SINGLETON.sum(0, mN / 2,
      k -> Binomial.binomial(mN, 2 * k).multiply(Binomial.binomial(2 * k, k)).multiply(mMotzkin.a(mN - 2 * k)));
  }
}
