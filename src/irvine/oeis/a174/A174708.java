package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A174708 The number of permutations p of {1,...,n} satisfying |p(i)-p(i+1)| is in {4,5} for i from 1 to n-1.
 * @author Gregory Morse
 */
public class A174708 extends Sequence1 {

  private final Sequence mPaths = BoundedStepPermutations.withAllowedSteps(1, 4, 5);

  @Override
  public Z next() {
    return mPaths.next();
  }
}
