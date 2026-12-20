package irvine.oeis.a049;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A049980 a(n) is the number of arithmetic progressions of positive integers, strictly increasing with sum n.
 * @author Sean A. Irvine
 */
public class A049980 extends Sequence1 {

  private final A049990 mProgressions = new A049990();
  private long mN = 0;

  @Override
  public Z next() {
    // Remove constant progressions of length at least two, then add the singleton.
    return mProgressions.next().subtract(Functions.SIGMA0.z(++mN)).add(2);
  }
}
