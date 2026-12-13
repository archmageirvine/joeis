package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A174703 The number of permutations p of {1,...,n} such that |p(i)-p(i+1)| is in {2,3} for all i from 1 to n-1.
 * @author Gregory Morse
 */
public class A174703 extends Sequence1 {

  private final Sequence mPaths = BoundedStepPermutations.withAllowedSteps(1, 2, 3);

  @Override
  public Z next() {
    return mPaths.next();
  }
}
