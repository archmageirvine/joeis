package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.Sequence0;

/**
 * A001341 Expansion of e.g.f. 6*exp(x)/(1-x)^4.
 * @author Sean A. Irvine
 */
public class A001341 extends Sequence0 {

  private final DifferenceSequence mDiff = new DifferenceSequence(new A001340());

  @Override
  public Z next() {
    return mDiff.next();
  }
}
