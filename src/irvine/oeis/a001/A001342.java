package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.Sequence0;

/**
 * A001342 E.g.f.: 24*exp(x)/(1-x)^5.
 * @author Sean A. Irvine
 */
public class A001342 extends Sequence0 {

  private final DifferenceSequence mDiff = new DifferenceSequence(new A001341());

  @Override
  public Z next() {
    return mDiff.next();
  }
}
