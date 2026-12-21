package irvine.oeis.a328;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328966 Number of strict factorizations of n with integer average.
 * @author Gregory Morse
 */
public class A328966 extends LambdaSequence {

  /** Construct the sequence. */
  public A328966() {
    super(2, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.DISTINCT_INTEGRAL_MEAN));
  }
}
