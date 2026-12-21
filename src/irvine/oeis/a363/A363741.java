package irvine.oeis.a363;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363741 Number of factorizations of n satisfying (mean) = (median) = (mode), assuming there is a unique mode.
 * @author Gregory Morse
 */
public class A363741 extends LambdaSequence {

  /** Construct the sequence. */
  public A363741() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.EQUAL_MEAN_MEDIAN_MODE));
  }
}
