package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A328648 Number of permutations p of [n] such that |p(i) - p(i-1)| is in {2,7} for all i from 2 to n.
 * @author Gregory Morse
 */
public class A328648 extends Sequence0 {

  private final Sequence mPaths = BoundedStepPermutations.withAllowedSteps(0, 2, 7);

  @Override
  public Z next() {
    return mPaths.next();
  }
}
