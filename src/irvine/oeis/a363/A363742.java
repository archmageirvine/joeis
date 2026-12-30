package irvine.oeis.a363;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363742 Number of integer factorizations of n with different mean, median, and mode.
 * @author Gregory Morse
 */
public class A363742 extends LambdaSequence {

  /** Construct the sequence. */
  public A363742() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.DIFFERENT_MEAN_MEDIAN_MODE));
  }
}
