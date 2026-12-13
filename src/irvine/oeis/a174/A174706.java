package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A174706 The number of permutations p of {1,...,n} such that |p(i)-p(i+1)| is in {3,4} for all i from 1 to n-1.
 * @author Gregory Morse
 */
public class A174706 extends Sequence1 {

  private final Sequence mPaths = BoundedStepPermutations.withAllowedSteps(1, 3, 4);

  @Override
  public Z next() {
    return mPaths.next();
  }
}
