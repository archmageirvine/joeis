package irvine.oeis.a359;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A359910 Number of odd-length integer factorizations of n into factors &gt; 1 with the same mean as median.
 * @author Gregory Morse
 */
public class A359910 extends LambdaSequence {

  /** Construct the sequence. */
  public A359910() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.ODD_MEAN_EQUALS_MEDIAN));
  }
}
