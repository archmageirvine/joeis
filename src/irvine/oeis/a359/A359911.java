package irvine.oeis.a359;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A359911 Number of integer factorizations of n into factors &gt; 1 without the same mean as median.
 * @author Gregory Morse
 */
public class A359911 extends LambdaSequence {

  /** Construct the sequence. */
  public A359911() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.MEAN_DIFFERS_FROM_MEDIAN));
  }
}
