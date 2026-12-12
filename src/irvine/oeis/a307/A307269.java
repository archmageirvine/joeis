package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A307269 Number of permutations p of [n] such that |p(i) - p(i-1)| is in {2,5} for all i from 2 to n.
 * @author Gregory Morse
 */
public class A307269 extends Sequence0 {

  private final Sequence mPaths = BoundedStepPermutations.withAllowedSteps(0, 2, 5);

  @Override
  public Z next() {
    return mPaths.next();
  }
}
