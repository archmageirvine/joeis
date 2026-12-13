package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A174704 The number of permutations p of {1,...,n} such that |p(i)-p(i+1)| is in {2,3,4} for all i from 1 to n-1.
 * @author Gregory Morse
 */
public class A174704 extends Sequence0 {

  private final Sequence mPaths = BoundedStepPermutations.withAllowedSteps(0, 2, 3, 4);

  @Override
  public Z next() {
    return mPaths.next();
  }
}
