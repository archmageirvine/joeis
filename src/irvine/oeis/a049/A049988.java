package irvine.oeis.a049;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A049988 Number of nondecreasing arithmetic progressions of positive integers with sum n.
 * @author Sean A. Irvine
 */
public class A049988 extends Sequence0 {

  private final A049990 mProgressions = new A049990();
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return mProgressions.next().add(1);
  }
}
